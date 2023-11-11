import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {Product, ProductPagination} from "../../../../core/models/inventaire.model";
import {ProduitServiceService} from "../../services/produit-service.service";
import {CrudProduitsServicesComponent} from "../../components/crud-produits-services/crud-produits-services.component";

@Component({
  selector: 'easy-station-produits-services',
  templateUrl: './produits-services.component.html',
  styleUrls: ['./produits-services.component.scss']
})
export class ProduitsServicesComponent implements OnInit {

  data$!: Observable<AppDataState<Product[]>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  constructor(private service:ProduitServiceService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.searchPompe()
  }

  searchPompe() {
    this.data$ = this.service.getAllProductService().pipe(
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
      ref: this.fb.control(""),
      cout: this.fb.control(""),
      prix: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(product: Product) {
    this.openWindows(ViewMode.DETAILS,product)
  }

  edit(product: Product) {
    this.openWindows(ViewMode.UPDATE,product)
  }

  delete(produit: Product) {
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
        from:'PRODUIT',
        data:produit
      }
    },);
  }

  openWindows(mode:ViewMode,produit?:Product){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudProduitsServicesComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        produit:produit
      },
    },);
  }

}
