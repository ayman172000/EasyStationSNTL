import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {CrudPompeComponent} from "../../../gestion-carburant/components/crud-pompe/crud-pompe.component";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {SortiePompe} from "../../../../core/models/ventes";
import {SortiePompesService} from "../../services/sortie-pompes.service";
import {DialogSortiePompeComponent} from "../../components/dialog-sortie-pompe/dialog-sortie-pompe.component";
import {PompeDTO} from "../../../../core/models/gestion-carburant.model";
import {PompeService} from "../../../gestion-carburant/services/pompe.service";
import {PompisteDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../../HR/service/gestion-employe.service";

@Component({
  selector: 'easy-station-sortie-pompes',
  templateUrl: './sortie-pompes.component.html',
  styleUrls: ['./sortie-pompes.component.scss']
})
export class SortiePompesComponent implements OnInit {

  data$!: Observable<AppDataState<ObjectPagination<SortiePompe>>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "date";
  searchFormGroup!: FormGroup;
  pompe!:PompeDTO[]
  pompiste!:PompisteDTO[]
  positions = NbGlobalPhysicalPosition;
  constructor(private service:SortiePompesService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private pompeService:PompeService,private pompisteService:GestionEmployeService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.search()
  }

  search() {
    this.data$ = this.service.getAllSortiePompe(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value).pipe(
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
    this.pompeService.getAllPompewithoutPagination().subscribe({
    next:(data)=>{
      this.pompe=data
    },error:()=>{

      }
    })
    this.pompisteService.getAllPompiste().subscribe({
      next:(data)=>{
        this.pompiste=data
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
      lastIndex: this.fb.control(""),
      curentIndex: this.fb.control(""),
      totalVendueEnLitre: this.fb.control(""),
      totalVendueEnDh: this.fb.control(""),
      pompe: this.fb.control(""),
      carburant: this.fb.control(""),
      pompistes: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(sortie:SortiePompe) {
    this.openWindows(ViewMode.DETAILS,sortie)
  }

  edit(sortie:SortiePompe) {
    this.openWindows(ViewMode.UPDATE,sortie)
  }

  delete(sortie:SortiePompe) {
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

  openWindows(mode:ViewMode,sortie?:SortiePompe){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(DialogSortiePompeComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        sortie:sortie
      },
    },);
  }

}


