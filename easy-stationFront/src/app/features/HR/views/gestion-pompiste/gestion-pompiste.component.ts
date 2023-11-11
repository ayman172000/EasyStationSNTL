import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {EmployeeDTO, PompisteDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../service/gestion-employe.service";
import {CrudEmployeComponent} from "../../component/crud-employe/crud-employe.component";
import {OperationService} from "../../../../core/models/service-auto.model";
import {Router} from "@angular/router";

@Component({
  selector: 'easy-station-gestion-pompiste',
  templateUrl: './gestion-pompiste.component.html',
  styleUrls: ['./gestion-pompiste.component.scss']
})
export class GestionPompisteComponent implements OnInit {

  data$!: Observable<AppDataState<PompisteDTO[]>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  selectedPompiste!: number;
  constructor(private service:GestionEmployeService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,private router:Router) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.searchPompiste()
  }

  searchPompiste() {
    this.data$ = this.service.serachPompiste(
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

  sortBy(value: string) {
    if (this.sortValue == value.toString()) {
      this.sortDirection = !this.sortDirection;
    } else {
      this.sortDirection = true;
      this.sortValue = value;
    }
    this.searchPompiste();
  }

  toTotalPages(i: number) {
    return new Array(i);
  }

  onElementPerPageChange(event: string) {
    this.elementPerPage = +event;
    this.pageNumber = 0;
    this.searchPompiste();

  }

  onPageNumberChange(event: number) {
    this.pageNumber = event;
    this.searchPompiste()
  }

  onSearch() {
    this.searchFormGroup.valueChanges.pipe(
      debounceTime(1000)).subscribe(() => {
        this.searchPompiste();
      }
    );  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      nom: this.fb.control(""),
      prenom: this.fb.control(""),
      salary: this.fb.control(""),
    });
    this.onSearch();
  }

  addEmployee(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(employee: EmployeeDTO) {
    this.openWindows(ViewMode.DETAILS,employee)
  }

  editEmployee(employee: EmployeeDTO) {
    this.openWindows(ViewMode.UPDATE,employee)
  }

  deleteEmployee(employe: EmployeeDTO) {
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
        from:'POMPISTE',
        data:employe
      }
    },);
  }

  openWindows(mode:ViewMode,employee?:EmployeeDTO){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudEmployeComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        employee:employee,
        from:"pompiste"
      },
    },);
  }

  showContextMenu: boolean=false

  toggleContextMenu(c:PompisteDTO) {
    this.selectedPompiste=c.id
    this.showContextMenu = !this.showContextMenu;
  }

  navigateToEmloyeAccount(pompiste: PompisteDTO) {
    this.router.navigateByUrl('emloyee/compte/' + pompiste.id);
  }

}
