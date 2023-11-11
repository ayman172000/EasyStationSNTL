import {Component, OnInit} from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {OperationService, OperationServiceDetails} from "../../../../core/models/service-auto.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {ServiceAutoService} from "../../services/service-auto.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ActivatedRoute} from "@angular/router";
import {
  DialogAddOperationServiceDetailsComponent
} from "../dialog-add-operation-service-details/dialog-add-operation-service-details.component";
import {DeleteLigneServiceComponent} from "../delete-ligne-service/delete-ligne-service.component";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {HttpClient} from "@angular/common/http";

@Component({
  selector: 'easy-station-details-operations-service',
  templateUrl: './details-operations-service.component.html',
  styleUrls: ['./details-operations-service.component.scss']
})
export class DetailsOperationsServiceComponent implements OnInit {

  data$!: Observable<AppDataState<OperationServiceDetails[]>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "product.nom";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  operationId!:number


   pageSize!: number;
   items: OperationServiceDetails[] = [];
   source!: string;

  currentPage = 1;
  totalPages!: number;
  pages?: number[];
  searchCode = '';
  searchLibelle=''
  constructor(private service:ServiceAutoService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private route:ActivatedRoute,private _http:HttpClient) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.operationId=this.route.snapshot.params['id']
    this.search()
    if (this.items && this.items.length > 0) {
      this.calculateTotalPages();
      this.goToPage(1);
    }
  }

  calculateTotalPages() {
    const filteredItems = this.filterItems();
    this.totalPages = Math.ceil(filteredItems.length / this.pageSize);
    this.pages = Array(this.totalPages).fill(0).map((_, index) => index + 1);
  }

  filterItems() {
    if (this.items && this.items.length > 0) {
      return this.items.filter(item =>
        item.product.nom.includes('')
        && item.product.prix==0
        && item.quantite==0
        && item.remise==0
        && (item.product.prix * item.quantite) == 0
      );
    }
    return [];
  }


  goToPage(page: number) {
    if (page < 1 || page > this.totalPages) {
      return;
    }

    this.currentPage = page;
  }

  getCurrentPageItems() {
    const startIndex = (this.currentPage - 1) * this.pageSize;
    const endIndex = startIndex + this.pageSize;
    const filteredItems = this.filterItems();

    if (filteredItems) {
      return filteredItems.slice(startIndex, endIndex);
    }

    return [];
  }

  search() {
    this.data$ = this.service.searchOperationsDetails(
      this.operationId).pipe(
      map(response => {
        this.items=response
        console.log(this.items)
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
      date: this.fb.control(""),
      client: this.fb.control(""),
      voiture: this.fb.control(""),
      operateur: this.fb.control(""),
      etatOperation: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(operationsDetails: OperationServiceDetails) {
    this.openWindows(ViewMode.DETAILS,operationsDetails)
  }

  edit(operationsDetails: OperationServiceDetails) {
    this.openWindows(ViewMode.UPDATE,operationsDetails)
  }

  delete(operationsDetails: OperationServiceDetails) {
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    if(operationsDetails.product.service)
    {
      const windowRef=this.windowService.open(ConfirmDeleteComponent, {
        hasBackdrop:false,
        closeOnEsc:false,
        buttons:buttonsConfig,
        closeOnBackdropClick:false,
        context:{
          data:operationsDetails.detailsOperationServiceId,
          from:"operationService-Service",
        }
      },);
    }else {

      const windowRef=this.windowService.open(DeleteLigneServiceComponent, {
        hasBackdrop:false,
        closeOnEsc:false,
        buttons:buttonsConfig,
        closeOnBackdropClick:false,
        context:{
          productId:operationsDetails.product.idProduit,
          qte:operationsDetails.quantite,
          lingeOperationid:operationsDetails.detailsOperationServiceId
        }
      },);
    }
  }

  openWindows(mode:ViewMode,operationsDetails?: OperationServiceDetails){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(DialogAddOperationServiceDetailsComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        operationId:this.operationId,
        operationsDetails:operationsDetails
      },
      title:mode===ViewMode.ADD?"Ajouter une ligne de service":"Modifier une ligne de service"
    },);
  }

  onPageSizeChange(pageSize: number) {
    this.pageSize=pageSize;
    this.calculateTotalPages();
    this.goToPage(1);
  }


  immprimmer() {

    this._http.post<ArrayBuffer>("http://localhost:9090/generate/operation-service", this.items[0].operationService, {
      responseType: 'arraybuffer' as 'json'
    }).subscribe({
      next: (data: ArrayBuffer) => {
        const blob = new Blob([data], {type: 'application/pdf'});
        const pdfUrl = URL.createObjectURL(blob);
        window.open(pdfUrl, '_blank');
      },
      error: (error) => {
        console.error('Erreur lors de la génération de la facture :', error);
      }
    })
  }

}
