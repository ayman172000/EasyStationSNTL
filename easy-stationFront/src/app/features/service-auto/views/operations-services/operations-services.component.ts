import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {ServiceAutoService} from "../../services/service-auto.service";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {OperationService} from "../../../../core/models/service-auto.model";
import {
  CrudOperationsServicesComponent
} from "../../components/crud-operations-services/crud-operations-services.component";
import {ActivatedRoute, Router} from "@angular/router";
import {
  ReglerOperationDialogComponent
} from "../../components/regler-operation-dialog/regler-operation-dialog.component";
import {Client, Voiture} from "../../../../core/models/gestion-clients.model";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {GestionParcAutoService} from "../../../gestion-clients/services/gestion-parc-auto.service";
import {OperateurDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../../HR/service/gestion-employe.service";

@Component({
  selector: 'easy-station-operations-services',
  templateUrl: './operations-services.component.html',
  styleUrls: ['./operations-services.component.scss']
})
export class OperationsServicesComponent implements OnInit {

  data$!: Observable<AppDataState<ObjectPagination<OperationService>>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "date";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  voitureId!:number
  selectedOperation!: number;
  showContextMenu: boolean=false
  clients!: Client[];
  voitures!: Voiture[];
  operateurs!: OperateurDTO[];
  constructor(private service:ServiceAutoService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private router:Router,private route:ActivatedRoute,
              private clientService:GestionClientsService,private voitureService:GestionParcAutoService,
              private operateurService:GestionEmployeService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.voitureId=this.route.snapshot.params['vid']
    this.search()
  }

  search() {
    this.operateurService.getAllOperateur().subscribe({
      next:(data)=>{
        this.operateurs=data
      },error:()=>{

      }
    })
    this.voitureService.getListVoiture().subscribe({
      next:(data)=>{
        this.voitures=data
      },error:()=>{

      }
    })
    this.clientService.getListClient().subscribe({
      next:(data)=>{
        this.clients=data
      },error:()=>{

      }
    })
    if(this.voitureId)
    {
      this.data$ = this.service.searchOperationsByCar(this.voitureId,
        this.pageNumber,
        this.elementPerPage,
        this.sortDirection ? "ASC":"DESC",
        this.sortValue).pipe(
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
    }else
    {
      this.data$ = this.service.searchOperations(
        this.pageNumber,
        this.elementPerPage,
        this.sortDirection ? "ASC":"DESC",
        this.sortValue,
        this.searchFormGroup.value).pipe(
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
      client: this.fb.control(""),
      voiture: this.fb.control(""),
      operateur: this.fb.control(""),
      etatOperation: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(operation: OperationService) {
    this.openWindows(ViewMode.DETAILS,operation)
  }

  edit(operations: OperationService) {
    this.openWindows(ViewMode.UPDATE,operations)
  }

  delete(operations: OperationService) {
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
        from:'OPERATION_SERVICE',
        data:operations
      }
    },);
  }

  openWindows(mode:ViewMode,operations?:OperationService){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudOperationsServicesComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        operation:operations,
      },
      title:"Initier une operations"
    },);
  }



  toggleContextMenu(c:OperationService) {
    this.selectedOperation=c.operationServiceId
    this.showContextMenu = !this.showContextMenu;
  }

  navigateToDetailsOperation(operation: OperationService) {
    this.router.navigateByUrl('operations-services/details/' + operation.operationServiceId);
  }

  Regler(c: OperationService) {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(ReglerOperationDialogComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        operation:c,
      },
      title:"Regler une operation"
    },);
  }

  goToFacture(c: OperationService) {
    this.router.navigateByUrl('')
  }

  facturer(c: OperationService) {

  }
}
