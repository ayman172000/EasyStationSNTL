import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from 'rxjs';
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {VenteDirect} from "../../../../core/models/ventes";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {VentesDirectService} from "../../services/ventes-direct.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {CrudPompeComponent} from "../../../gestion-carburant/components/crud-pompe/crud-pompe.component";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {Client} from "../../../../core/models/gestion-clients.model";

@Component({
  selector: 'easy-station-vente-direct',
  templateUrl: './vente-direct.component.html',
  styleUrls: ['./vente-direct.component.scss']
})
export class VenteDirectComponent implements OnInit {

  data$!: Observable<AppDataState<ObjectPagination<VenteDirect>>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "date";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  clients!:Client[]
  constructor(private service:VentesDirectService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private clientService:GestionClientsService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.search()
  }

  search() {
    this.data$ = this.service.getAllVenteDirect(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value).pipe(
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
      montant: this.fb.control(""),
      client: this.fb.control(""),
      commande: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(vente:VenteDirect) {
    this.openWindows(ViewMode.DETAILS,vente)
  }

  edit(vente:VenteDirect) {
    this.openWindows(ViewMode.UPDATE,vente)
  }

  delete(vente:VenteDirect) {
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

  openWindows(mode:ViewMode,vente?:VenteDirect){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudPompeComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        vente:vente
      },
    },);
  }

}


