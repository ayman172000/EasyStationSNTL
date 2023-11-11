import { Component, OnInit } from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ObjectPagination} from "../../../../_shared/shared/models";
import {Facture, VenteDirect} from "../../../../core/models/ventes";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {VentesDirectService} from "../../services/ventes-direct.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {CrudPompeComponent} from "../../../gestion-carburant/components/crud-pompe/crud-pompe.component";
import {FacturesDevisService} from "../../services/factures-devis.service";
import {DialogFactureComponent} from "../../components/dialog-facture/dialog-facture.component";
import {Client} from "../../../../core/models/gestion-clients.model";
import {Router} from "@angular/router";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {HttpClient} from "@angular/common/http";

@Component({
  selector: 'easy-station-factures',
  templateUrl: './factures.component.html',
  styleUrls: ['./factures.component.scss']
})
export class FacturesComponent implements OnInit {

  data$!: Observable<AppDataState<ObjectPagination<Facture>>>
  readonly DataStateEnum = DataStateEnum;
  readonly view = ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "date";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  clients!: Client[]
  items = [
    {title: 'Details'},
  ];

  constructor(private service: FacturesDevisService,
              private utilsService: UtilsService,
              private fb: FormBuilder,
              private windowService: NbWindowService,
              private router: Router,
              private clientService: GestionClientsService,
              private _http: HttpClient) {
  }

  ngOnInit(): void {
    this.initSearchForm()
    this.search()
  }

  search() {
    this.data$ = this.service.getAllFacture(this.pageNumber, this.elementPerPage, this.sortDirection ? "ASC" : "DESC", this.sortValue, this.searchFormGroup.value).pipe(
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
    this.clientService.getListClient().subscribe({
      next: (data) => {
        this.clients = data
      }, error: () => {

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
    );
  }

  initSearchForm() {
    this.searchFormGroup = this.fb.group({
      date: this.fb.control(""),
      total: this.fb.control(""),
      tauxTVA: this.fb.control(""),
      client: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(facture: Facture) {
    this.openWindows(ViewMode.DETAILS, facture)
  }

  edit(facture: Facture) {
    this.openWindows(ViewMode.UPDATE, facture)
  }

  delete(facture: Facture) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(ConfirmDeleteComponent, {
      hasBackdrop: false,
      closeOnEsc: false,
      buttons: buttonsConfig,
      closeOnBackdropClick: false,
    },);
  }

  openWindows(mode: ViewMode, facture?: Facture) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(DialogFactureComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      context: {
        viewMode: mode,
        facture: facture
      },
    },);
  }

  showContextMenu: boolean = false
  factureId!: number

  toggleContextMenu(c: Facture) {
    this.showContextMenu = !this.showContextMenu;
    this.factureId = c.factureId
  }

  navigateToDetails(c: Facture) {
    this.router.navigateByUrl('factures/details/' + c.factureId);
  }


  imprrimer(c: Facture) {
    this._http.post<ArrayBuffer>("http://localhost:9090/generate/facture", c, {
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

export interface SearchDevisFactureRequest
{
  date:string
  total:number
  client:string
}
