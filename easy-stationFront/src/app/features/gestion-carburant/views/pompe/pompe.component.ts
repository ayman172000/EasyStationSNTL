import {Component, OnInit} from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith, Subject} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {PompeDTO, PompePagination, ReservoirDTO} from "../../../../core/models/gestion-carburant.model";
import {PompeService} from "../../services/pompe.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowRef, NbWindowService} from "@nebular/theme";
import {CrudPompeComponent} from "../../components/crud-pompe/crud-pompe.component";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {ReservoirService} from "../../services/reservoir.service";

@Component({
  selector: 'easy-station-pompe',
  templateUrl: './pompe.component.html',
  styleUrls: ['./pompe.component.scss']
})
export class PompeComponent implements OnInit {

  data$!: Observable<AppDataState<PompePagination>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  reservoirs!: ReservoirDTO[];
  constructor(private service:PompeService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private reservoirService:ReservoirService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.searchPompe()
  }

  searchPompe() {
    this.data$ = this.service.getAllPompe(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value).pipe(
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
    this.reservoirService.getAllReservoirs().subscribe({
      next:(data)=>{
        this.reservoirs=data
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
    this.searchPompe();
  }

  toTotalPages(i: number) {
    return new Array(i);
  }

  onElementPerPageChange(event: string) {
    this.elementPerPage = +event;
    this.pageNumber = 0;
    this.searchPompe();

  }

  onPageNumberChange(event: number) {
    this.pageNumber = event;
    this.searchPompe()
  }

  onSearch() {
    this.searchFormGroup.valueChanges.pipe(
      debounceTime(1000)).subscribe(() => {
        this.searchPompe();
      }
    );  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      nom: this.fb.control(""),
      indice: this.fb.control(""),
      reservoir: this.fb.control(""),
      carburant: this.fb.control(""),
      melange: this.fb.control(""),
    });
    this.onSearch();
  }

  addPompe(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(pompe: PompeDTO) {
    this.openWindows(ViewMode.DETAILS,pompe)
  }

  editPompe(pompe: PompeDTO) {
    this.openWindows(ViewMode.UPDATE,pompe)
  }

  deletePompe(pompe: PompeDTO) {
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
        from:'POMPE',
        data:pompe
      }
    },);
  }

  openWindows(mode:ViewMode,pompe?:PompeDTO){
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
        pompe:pompe
      },
    },);
  }
}
