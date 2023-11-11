import {Component, OnInit, ViewChild} from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {
  NbContextMenuDirective,
  NbGlobalPhysicalPosition,
  NbMenuService,
  NbWindowControlButtonsConfig,
  NbWindowService
} from "@nebular/theme";
import {UtilsService} from "../../../../core/services/utils.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {Client, ClientPagination} from "../../../../core/models/gestion-clients.model";
import {GestionClientsService} from "../../services/gestion-clients.service";
import {CrudClientsComponent} from "../../components/crud-clients/crud-clients.component";
import {Router} from "@angular/router";

@Component({
  selector: 'easy-station-gestion-clients',
  templateUrl: './gestion-clients.component.html',
  styleUrls: ['./gestion-clients.component.scss']
})
export class GestionClientsComponent implements OnInit {

  data$!: Observable<AppDataState<ClientPagination>>
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 5;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "nomComplet";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  items = [
    { title: 'Compte' },
    { title: 'Parc-auto' },
  ];

  constructor(private service:GestionClientsService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private readonly nbMenuService: NbMenuService,private router:Router) { }

  @ViewChild(NbContextMenuDirective) contextMenu!: NbContextMenuDirective;
  ngOnInit(): void {
    this.initSearchForm()
    this.search()
  }
  showContextMenu: boolean=false
  selectedClient!:number
  toggleContextMenu(c:Client) {
    this.selectedClient=c.clientId
    this.showContextMenu = !this.showContextMenu;
  }

  navigateToCompte(client: Client) {
    this.router.navigateByUrl('comptes-clients/client/' + client.clientId);
  }

  navigateToParcAuto(client: Client) {
    this.router.navigateByUrl('parc-auto/client/' + client.clientId);
  }


  search() {
    this.data$ = this.service.search(this.pageNumber,this.elementPerPage,this.sortDirection ? "ASC":"DESC",this.sortValue,this.searchFormGroup.value).pipe(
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
      nomComplet: this.fb.control(""),
      ice: this.fb.control(""),
      raisonSocial: this.fb.control(""),
      addresseMail: this.fb.control(""),
      representantSte: this.fb.control(""),
      telrepresentant: this.fb.control(""),
    });
    this.onSearch();
  }

  add(event: Event) {
    event.stopPropagation()
    this.openWindows(ViewMode.ADD)
  }

  getDetails(client: Client) {
    this.openWindows(ViewMode.DETAILS,client)
  }

  edit(client: Client) {
    this.openWindows(ViewMode.UPDATE,client)
  }

  delete(client: Client) {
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
        from:'CLIENT',
        data:client
      }
    },);
  }

  openWindows(mode:ViewMode,client?:Client){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudClientsComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        client:client
      },
    },);
  }

}

export interface SearchClientRequest {
  nomComplet:string
  ice:string
  raisonSocial:string
  addresseMail:string
  representantSte:string
  telrepresentant:string
}
