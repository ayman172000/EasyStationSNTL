import {Component, OnInit} from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {GestionFournisseurService} from "../../services/gestion-fournisseur.service";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {CrudFournisseurComponent} from "../../components/crud-fournisseur/crud-fournisseur.component";
import {FournisseurDTO, FournisseurPagination} from "../../../../core/models/inventoty.model";
import {Router} from "@angular/router";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";

@Component({
  selector: 'easy-station-gestion-fournisseur',
  templateUrl: './gestion-fournisseur.component.html',
  styleUrls: ['./gestion-fournisseur.component.scss']
})
export class GestionFournisseurComponent implements OnInit {

  data$!: Observable<AppDataState<FournisseurPagination>>
  errorMessage!: string;
  readonly DataStateEnum = DataStateEnum;
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = true;
  sortValue: string = "nomComplet";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  selectedFournisseur!: number;
  constructor(private service:GestionFournisseurService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService:NbWindowService,
              private router:Router) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.searchFournisseur()
  }

  searchFournisseur() {
    this.data$ = this.service.searchFournisseur(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value).pipe(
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
    this.searchFournisseur();
  }

  toTotalPages(i: number) {
    return new Array(i);
  }

  onElementPerPageChange(event: string) {
    this.elementPerPage = +event;
    this.pageNumber = 0;
    this.searchFournisseur();

  }

  onPageNumberChange(event: number) {
    this.pageNumber = event;
    this.searchFournisseur()
  }

  // onSearch(value: string, event: any) {
  onSearch() {
    this.searchFormGroup.valueChanges.pipe(
      debounceTime(1000)).subscribe(() => {
        this.searchFournisseur();
      }
    );  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      nomComplet: this.fb.control(""),
      ice: this.fb.control(""),
      tel: this.fb.control(""),
      mail: this.fb.control(""),
    });
    this.onSearch();
  }



  addFournisseur(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  openWindows(mode:ViewMode,fournisseur?:FournisseurDTO) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(CrudFournisseurComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      context: {
        viewMode: mode,
        fournisseur: fournisseur
      },
    },);
  }

  editFournisseur(c: FournisseurDTO) {
    this.openWindows(ViewMode.UPDATE,c)
  }

  deleteFournisseur(c: FournisseurDTO) {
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
        from:'FOURNISSEUR',
        data:c
      }
    },);
  }
  showContextMenu: boolean=false

  toggleContextMenu(id:number) {
    this.selectedFournisseur=id
    this.showContextMenu = !this.showContextMenu;
  }

  navigateToListCommande(c: FournisseurDTO) {
    this.router.navigateByUrl('commandes/fournisseurs/' + c.fournisseurId);
  }

  navigateToCompte(c: FournisseurDTO) {
    this.router.navigateByUrl('fournisseurs/comptes/' + c.fournisseurId);
  }
}
