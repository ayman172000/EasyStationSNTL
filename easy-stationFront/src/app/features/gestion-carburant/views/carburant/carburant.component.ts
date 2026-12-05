import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {CarburantDTO, CarburantPagination} from "../../../../core/models/gestion-carburant.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {CarburantService} from "../../services/carburant.service";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {CrudCarburantComponent} from "../../components/crud-carburant/crud-carburant.component";
import {
  DialogChangementDesPrixComponent
} from "../../components/dialog-changement-des-prix/dialog-changement-des-prix.component";
import {DialogFactureComponent} from "../../../ventes/components/dialog-facture/dialog-facture.component";

@Component({
  selector: 'easy-station-carburant',
  templateUrl: './carburant.component.html',
  styleUrls: ['./carburant.component.scss']
})
export class CarburantComponent implements OnInit {

  data$!: Observable<AppDataState<CarburantPagination>>
  errorMessage!: string;
  readonly view=ViewMode
  readonly DataStateEnum = DataStateEnum;
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = true;
  sortValue: string = "nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  constructor(private service:CarburantService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService:NbWindowService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.searchCarburant()
  }

  searchCarburant() {
    this.data$ = this.service.searchCarburant(this.pageNumber,this.elementPerPage,this.sortDirection? "ASC":"DESC",this.sortValue,this.searchFormGroup.value).pipe(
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
    this.searchCarburant();
  }

  toTotalPages(i: number) {
    return new Array(i);
  }

  onElementPerPageChange(event: string) {
    this.elementPerPage = +event;
    this.pageNumber = 0;
    this.searchCarburant();

  }

  onPageNumberChange(event: number) {
    this.pageNumber = event;
    this.searchCarburant()
  }

  // onSearch(value: string, event: any) {
  onSearch() {
    this.searchFormGroup.valueChanges.pipe(
      debounceTime(1000)).subscribe(() => {
        this.searchCarburant();
      }
    );  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      nom: this.fb.control(""),
      ref: this.fb.control(""),
      cout: this.fb.control(""),
      prix: this.fb.control(""),
      remiseSntl: this.fb.control(""),
      codeSntl: this.fb.control(""),
    });
    this.onSearch();
  }

  onCrudPompe(viewMode: boolean, id?: number, deleteMode?:boolean) {
    /*const dialogRef =this.dialogService.open(CrudPompeComponent, {
      context: {
        viewMode: viewMode,
        id: id,
        delete:deleteMode
      },
      autoFocus:false,
    },);*/
  }

  addCarburant(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }
  editCarburant(carburant: CarburantDTO) {
    this.openWindows(ViewMode.UPDATE,carburant)
  }

  deleteCarburant(carburant: CarburantDTO) {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(ConfirmDeleteComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context:{
        from:'CARBURANT',
        data:carburant
      }
    },);
  }

  openWindows(mode:ViewMode,carburant?:CarburantDTO){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudCarburantComponent, {
      hasBackdrop:false,
      closeOnEsc:false,
      buttons:buttonsConfig,
      closeOnBackdropClick:false,
      context: {
        viewMode: mode,
        carburant:carburant
      },
    },);
  }

  openFactureWindows() {
    this.utilsService.displayInfo("cette fonct pas en encore implementé","info")
    /*const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    this.windowService.open(DialogFactureComponent, {
      hasBackdrop:false,
      closeOnEsc:false,
      buttons:buttonsConfig,
      closeOnBackdropClick:false,
    },);*/
  }

  openChabgePrice() {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    this.windowService.open(DialogChangementDesPrixComponent, {
      hasBackdrop:false,
      closeOnEsc:false,
      buttons:buttonsConfig,
      closeOnBackdropClick:false,
    },);
  }
}
