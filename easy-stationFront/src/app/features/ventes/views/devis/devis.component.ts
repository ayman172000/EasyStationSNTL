import {Component, OnInit} from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {Devis, Facture} from "../../../../core/models/ventes";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {FacturesDevisService} from "../../services/factures-devis.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {DialogDevisComponent} from "../../components/dialog-devis/dialog-devis.component";
import {Router} from "@angular/router";
import {SearchDevisFactureRequest} from "../factures/factures.component";
import {Client} from "../../../../core/models/gestion-clients.model";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";

@Component({
  selector: 'easy-station-devis',
  templateUrl: './devis.component.html',
  styleUrls: ['./devis.component.scss']
})
export class DevisComponent implements OnInit {

  data$!: Observable<AppDataState<ObjectPagination<Devis>>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "date";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  clients!:Client[]
  items = [
    { title: 'Details'},
  ];
  constructor(private service:FacturesDevisService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private router:Router,private clientService:GestionClientsService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.search()
  }

  search() {
    let req:SearchDevisFactureRequest={date:this.searchFormGroup.controls['date'].value,
      client:this.searchFormGroup.controls['client'].value,
      total:this.searchFormGroup.controls['totalApayer'].value}
    this.data$ = this.service.getAllDevis(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,req).pipe(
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

    this.clientService.getListClient().subscribe({
      next:(data)=>{
        this.clients=data
      },error:()=>{

      }
    })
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
      date: this.fb.control(""),
      totalApayer: this.fb.control(""),
      client: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(devis:Devis) {
    this.openWindows(ViewMode.DETAILS,devis)
  }

  edit(devis:Devis) {
    this.openWindows(ViewMode.UPDATE,devis)
  }

  delete(devis:Devis) {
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
      context:{
        from:'DEVIS',
        data:devis
      }
    },);
  }

  openWindows(mode:ViewMode,devis?:Devis){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(DialogDevisComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      title:mode==ViewMode.ADD?'Initier un devis':'Modifier un devis',
      context: {
        viewMode: mode,
        devis:devis
      },
    },);
  }

  showContextMenu: boolean=false
  devisId!:number

  toggleContextMenu(c:Devis) {
    this.showContextMenu = !this.showContextMenu;
    this.devisId=c.devisId
  }

  navigateToDetails(c: Devis) {
    this.router.navigateByUrl('devis/details/' + c.devisId);
  }

}
