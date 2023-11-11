import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {Voiture, VoiturePagination} from "../../../../core/models/gestion-clients.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {GestionParcAutoService} from "../../services/gestion-parc-auto.service";
import {CrudParcAutoComponent} from "../../components/crud-parc-auto/crud-parc-auto.component";
import {ActivatedRoute, Router} from "@angular/router";
import {DetailsVoitureComponent} from "../../components/details-voiture/details-voiture.component";

@Component({
  selector: 'easy-station-gestion-parc-auto',
  templateUrl: './gestion-parc-auto.component.html',
  styleUrls: ['./gestion-parc-auto.component.scss']
})
export class GestionParcAutoComponent implements OnInit {

  data$!: Observable<AppDataState<VoiturePagination>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "matricule";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  clientId!:number
  selectedCar!: number;

  constructor(private service:GestionParcAutoService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private route:ActivatedRoute,private router:Router) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.clientId=this.route.snapshot.params['id']
    this.search()
  }

  search() {
    if(this.clientId!=null)
    {
      this.data$ = this.service.searchVoitureByClient(this.clientId,this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue).pipe(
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
    }else {
      this.data$ = this.service.searchVoiture(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value).pipe(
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
      matricule: this.fb.control(""),
      numeroChassis: this.fb.control(""),
      model: this.fb.control(""),
      contourKilometrage: this.fb.control(""),
      carburant: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(voiture: Voiture) {
    this.openWindows(ViewMode.DETAILS,voiture)
  }

  edit(voiture: Voiture) {
    this.openWindows(ViewMode.UPDATE,voiture)
  }

  delete(voiture: Voiture) {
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
        from:'VOITURE',
        data:voiture
      }
    },);
  }

  openWindows(mode:ViewMode,voiture?: Voiture){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudParcAutoComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        voiture:voiture
      },
    },);
  }

  showContextMenu: boolean=false

  toggleContextMenu(id:number) {
    this.selectedCar=id
    this.showContextMenu = !this.showContextMenu;
  }

  navigateToOperationsList(v: Voiture) {
    this.router.navigateByUrl('operations-services/voiture/' + v.voitureId);
  }

  openDetailsDialog(v: Voiture) {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(DetailsVoitureComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        voiture:v
      },
      title:'Details voiture'
    },);
  }
}

export interface searchVoiture {
  matricule:string
  numeroChassis:string
  model:string
  contourKilometrage:number
  carburant:string
}
