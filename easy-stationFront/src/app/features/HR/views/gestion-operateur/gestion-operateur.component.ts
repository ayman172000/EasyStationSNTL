import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {EmployeeDTO, OperateurDTO} from "../../../../core/models/hr.modele";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {GestionEmployeService} from "../../service/gestion-employe.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {CrudEmployeComponent} from "../../component/crud-employe/crud-employe.component";
import {Router} from "@angular/router";
import {ObjectPagination} from "../../../../_shared/shared/models";

@Component({
  selector: 'easy-station-gestion-operateur',
  templateUrl: './gestion-operateur.component.html',
  styleUrls: ['./gestion-operateur.component.scss']
})
export class GestionOperateurComponent implements OnInit {

  data$!: Observable<AppDataState<ObjectPagination<OperateurDTO>>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  selectedOperateur!: number;
  constructor(private service:GestionEmployeService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,private router:Router) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.searchPompiste()
  }

  searchPompiste() {
    this.data$ = this.service.serachOperateur(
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
        from:'OPERATEUR',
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
        from:"opearteur"
      },
    },);
  }

  showContextMenu: boolean=false

  toggleContextMenu(c:OperateurDTO) {
    this.selectedOperateur=c.id
    this.showContextMenu = !this.showContextMenu;
  }

  navigateToEmloyeAccount(employee: EmployeeDTO) {
    this.router.navigateByUrl('emloyee/compte/' + employee.id);
  }

}
