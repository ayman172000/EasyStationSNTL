import {Component, OnInit} from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {Commande, DetailsCommande} from "../../../../core/models/inventoty.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {CommandesService} from "../../services/commandes.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ActivatedRoute} from "@angular/router";
import {CrudLigneCommandeComponent} from "../crud-ligne-commande/crud-ligne-commande.component";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {DepoterLigneCommandeComponent} from "../depoter-ligne-commande/depoter-ligne-commande.component";
import {
  DialogVenteDirectCommandeComponent
} from "../dialog-vente-direct-commande/dialog-vente-direct-commande.component";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";

@Component({
  selector: 'easy-station-details-commande',
  templateUrl: './details-commande.component.html',
  styleUrls: ['./details-commande.component.scss']
})
export class DetailsCommandeComponent implements OnInit {
  commande$!:Commande
  data$!: Observable<AppDataState<ObjectPagination<DetailsCommande>>>
  errorMessage!: string;
  readonly DataStateEnum = DataStateEnum;
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = true;
  sortValue: string = "product.nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;

  constructor(private service:CommandesService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService:NbWindowService,private route:ActivatedRoute) { }

  ngOnInit(): void {
    this.service.getCommandeById(this.route.snapshot.params['id']).subscribe({
      next: (data) => {
        this.commande$=data
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
    this.initSearchForm()
    this.search()
  }


  search() {
    this.data$ = this.service.getDetailsCommande(this.route.snapshot.params['id'],this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue).pipe(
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
      product: this.fb.control(""),
      quantiteDemande: this.fb.control(""),
      quantiteRecu: this.fb.control(""),
      quantiteDepoter: this.fb.control(""),
      quantiteVenduDirectement: this.fb.control(""),
    });
    this.onSearch();
  }



  add(event: Event) {
    event.stopPropagation()
    this.openWindows(this.commande$.typeCommande,this.commande$.commandeId,ViewMode.ADD)
  }
  edit(c: DetailsCommande) {
    this.openWindows(this.commande$.typeCommande,this.commande$.commandeId,ViewMode.UPDATE,c)

  }

  openWindows(typeCommande:string,commandeId:number,viewMode:ViewMode,detailsCommande?:DetailsCommande) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    this.windowService.open(CrudLigneCommandeComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      title: viewMode===ViewMode.ADD ? 'Ajouter une ligne de commande' : 'Modifier une ligne de commande',
      context:{
        typeCommande:typeCommande,
        commandeId:commandeId,
        detailsCommande:detailsCommande,
        viewMode:viewMode
      }
    },);
  }

  delete(c: DetailsCommande) {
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
        from:'DETAILS_COMMANDE',
        data:c
      }
    },);
  }



  showContextMenu: boolean=false
  selectedCommandeId!: number;

  toggleContextMenu(id:number) {
    this.selectedCommandeId=id
    this.showContextMenu = !this.showContextMenu;
  }

  depoter(c: DetailsCommande) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(DepoterLigneCommandeComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      title:"Depoter ligne de commande",
      context:{
        ligneCommandeId:c.id,
        typeCmd:c.commande.typeCommande,
        productId:c.product.idProduit
      }
    },);
  }

  venteDirect(c: DetailsCommande) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(DialogVenteDirectCommandeComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      context:{
        ligneCommande:c
      }
    },);
  }
}
