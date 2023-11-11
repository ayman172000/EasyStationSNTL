import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {DetailsDevis, Devis} from "../../../../core/models/ventes";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {FacturesDevisService} from "../../services/factures-devis.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ActivatedRoute, Router} from "@angular/router";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {DialogDevisComponent} from "../dialog-devis/dialog-devis.component";
import {DialogDetailsDevisComponent} from "../dialog-details-devis/dialog-details-devis.component";

@Component({
  selector: 'easy-station-details-devis',
  templateUrl: './details-devis.component.html',
  styleUrls: ['./details-devis.component.scss']
})
export class DetailsDevisComponent implements OnInit {

  data$!: Observable<AppDataState<DetailsDevis[]>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "product.nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  devisId!:number
  constructor(private service:FacturesDevisService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private router:Router,private route:ActivatedRoute) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.devisId=this.route.snapshot.params['id']
    this.search()
  }

  search() {
    this.data$ = this.service.getDetailsDevis(this.devisId)
      .pipe(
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
    if (this.sortValue == value.toString()) {
      this.sortDirection = !this.sortDirection;
    } else {
      this.sortDirection = true;
      this.sortValue = value;
    }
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
    this.openWindows(ViewMode.ADD,this.devisId)
  }

  getDetails(detailsDevis:DetailsDevis) {
    this.openWindows(ViewMode.DETAILS,this.devisId,detailsDevis)
  }

  edit(detailsDevis:DetailsDevis) {
    this.openWindows(ViewMode.UPDATE,this.devisId,detailsDevis)
  }

  delete(detailsDevis:DetailsDevis) {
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

  openWindows(mode:ViewMode,devisId:number,detailsDevis?:DetailsDevis){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(DialogDetailsDevisComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      //title:mode==ViewMode.ADD?'Initier un devis':'Modifier un devis',
      context: {
        viewMode: mode,
        detailsDevis:detailsDevis,
        devisId:devisId
      },
    },);
  }

}
