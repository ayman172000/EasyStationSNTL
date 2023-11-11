import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {DetailsDevis, DetailsFactures} from "../../../../core/models/ventes";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {FacturesDevisService} from "../../services/factures-devis.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ActivatedRoute, Router} from "@angular/router";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {DialogDevisComponent} from "../dialog-devis/dialog-devis.component";
import {DialogDetailsFacturesComponent} from "../dialog-details-factures/dialog-details-factures.component";

@Component({
  selector: 'easy-station-details-factures',
  templateUrl: './details-factures.component.html',
  styleUrls: ['./details-factures.component.scss']
})
export class DetailsFacturesComponent implements OnInit {

  data$!: Observable<AppDataState<DetailsFactures[]>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  searchFormGroup!: FormGroup;
  factureId!:number
  sortValue: string='';
  constructor(private service:FacturesDevisService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private router:Router,private route:ActivatedRoute) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.factureId=this.route.snapshot.params['id']
    this.search()
  }

  search() {
    this.data$ = this.service.gatDetailsFacturs(this.factureId).pipe(
      map(response => {
        return ({dataState: DataStateEnum.LOADED, data: response})
      }),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError(err => of({
        dataState: DataStateEnum.ERROR,
        errorMessage: err.message,
        this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      }))
    );
  }

  sortBy(value: string) {
    /*if (this.sortValue == value.toString()) {
      this.sortDirection = !this.sortDirection;
    } else {
      this.sortDirection = true;
      this.sortValue = value;
    }*/
    this.search();
  }

  toTotalPages(i: number) {
    return new Array(i);
  }

  onElementPerPageChange(event: string) {
    this.elementPerPage = +event;
    this.pageNumber = 0;
    this.search();

  }

  onPageNumberChange(event: number) {
    this.pageNumber = event;
    this.search()
  }

  onSearch() {
    this.searchFormGroup.valueChanges.pipe(
      debounceTime(1000)).subscribe(() => {
        this.search();
      }
    );  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      product: this.fb.control(""),
      quantite: this.fb.control(""),
      remise: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(detailsFactures:DetailsFactures) {
    this.openWindows(ViewMode.DETAILS,detailsFactures)
  }

  edit(detailsFactures:DetailsFactures) {
    this.openWindows(ViewMode.UPDATE,detailsFactures)
  }

  delete(detailsFactures:DetailsFactures) {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(ConfirmDeleteComponent, {
      hasBackdrop:false,
      closeOnEsc:false,
      buttons:buttonsConfig,
      closeOnBackdropClick:false,
    },);
  }

  openWindows(mode:ViewMode,detailsFactures?:DetailsFactures){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(DialogDetailsFacturesComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      //title:mode==ViewMode.ADD?'Initier un devis':'Modifier un devis',
      context: {
        viewMode: mode,
        detailsFactures:detailsFactures,
        factureId:this.factureId
      },
    },);
  }

}
