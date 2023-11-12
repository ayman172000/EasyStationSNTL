import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {Commande, FournisseurDTO} from "../../../../core/models/inventoty.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {CommandesService} from "../../services/commandes.service";
import {InitCommandeComponent} from "../../components/init-commande/init-commande.component";
import {ActivatedRoute, Router} from "@angular/router";
import {InfoCommandeComponent} from "../../components/info-commande/info-commande.component";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {GestionFournisseurService} from "../../services/gestion-fournisseur.service";

@Component({
  selector: 'easy-station-gestion-commande',
  templateUrl: './gestion-commande.component.html',
  styleUrls: ['./gestion-commande.component.scss']
})
export class GestionCommandeComponent implements OnInit {

  data$!: Observable<AppDataState<ObjectPagination<Commande>>>
  errorMessage!: string;
  readonly DataStateEnum = DataStateEnum;
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = true;
  sortValue: string = "dateCommande";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  selectedCommandeId!: number;
  fournisseurId!:number
  fournisseurs!:FournisseurDTO[]
  constructor(private service:CommandesService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService:NbWindowService,
              private router: Router,private route:ActivatedRoute,
              private fournisseurService:GestionFournisseurService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.fournisseurId=this.route.snapshot.params['fid']
    this.search()
  }


  search() {
    this.fournisseurService.getAllFournisseur().subscribe({
      next:(data)=>{
       this.fournisseurs=data
      }
    })
    if(this.fournisseurId)
    {
      this.data$ = this.service.searchCommande(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value,this.fournisseurId)
        .pipe(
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
      this.data$ = this.service.searchCommande(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value,0).pipe(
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

  // onSearch(value: string, event: any) {
  onSearch() {
    this.searchFormGroup.valueChanges.pipe(
      debounceTime(1000)).subscribe(() => {
        this.search();
      }
    );  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      dateCommande: this.fb.control(""),
      refCommande: this.fb.control(""),
      typeCommande: this.fb.control(""),
      fournisseur: this.fb.control(""),
      etatCommande: this.fb.control(""),
    });
    this.onSearch();
  }



  add(event: Event) {
    event.stopPropagation()
    this.openWindows()
  }

  openWindows() {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(InitCommandeComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      title:"Initier une commande"
    },);
  }


  delete(c: Commande) {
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
        from:'COMMANDE',
        data:c
      }
    },);
  }

  edit(c: Commande) {

  }

  showContextMenu: boolean=false

  toggleContextMenu(id:number) {
    this.selectedCommandeId=id
    this.showContextMenu = !this.showContextMenu;
  }

  navigateToDetails(c: Commande) {
    this.router.navigateByUrl('commandes/details/' + c.commandeId);
  }

  showdDetailsLivraison(c: Commande) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(InfoCommandeComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      title:"Infos Commande"
    },);
  }
}

export interface SearchCommandeRequest{
  dateCommande:string
  typeCommande:string
  fournisseur: string
  etatCommande:string
}
