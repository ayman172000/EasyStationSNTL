import {Component, Input, OnInit} from '@angular/core';
import {catchError, debounceTime, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup} from "@angular/forms";
import {NbGlobalPhysicalPosition, NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {Client} from "../../../../core/models/gestion-clients.model";
import {VentesDirectService} from "../../services/ventes-direct.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {ConfirmDeleteComponent} from "../../../../_shared/shared/components/confirm-delete/confirm-delete.component";
import {CrudPompeComponent} from "../../../gestion-carburant/components/crud-pompe/crud-pompe.component";
import {HttpClient} from "@angular/common/http";
import {environment} from "../../../../../environments/environment";
import {Router} from "@angular/router";

@Component({
  selector: 'easy-station-list-vignettes',
  templateUrl: './list-vignettes.component.html',
  styleUrls: ['./list-vignettes.component.scss']
})
export class ListVignettesComponent implements OnInit {

  data$: Vignette[]=[]
  loading:boolean=true
  readonly DataStateEnum = DataStateEnum;
  readonly view=ViewMode
  elementPerPage = 10;
  pageNumber = 0;
  sortDirection = false;
  sortValue: string = "date";
  searchFormGroup!: FormGroup;
  positions = NbGlobalPhysicalPosition;
  clients!:Client[]
  constructor(private service:VentesDirectService,private utilsService:UtilsService,
              private fb:FormBuilder,private windowService: NbWindowService,
              private clientService:GestionClientsService,private _http:HttpClient,
              private _router:Router) { }

  ngOnInit(): void {
    this.initSearchForm()
    this.search()
  }

  search() {
    this.loading=true
    this._http.get<Vignette[]>(environment.api.url+"vignettes").subscribe(
      {
        next:(data)=>{
          console.log(data.length)
          this.data$=data
          this.loading=false
        },error:(err)=>{
          this.loading=false
        }
      }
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
      NULERO_BON:this.fb.control(""),
      DATE_BON:this.fb.control(""),
      MATRICULE:this.fb.control(""),
      KILOMETRAGE:this.fb.control(""),
      QUANTITE:this.fb.control(""),
      PRODUIT:this.fb.control(""),
      factured:this.fb.control(""),
      avecTimber:this.fb.control(""),
    });
    this.onSearch();
  }



  edit(vignette:Vignette) {
    if(!vignette.factured)
      this._router.navigateByUrl('vignette/'+vignette.id)
  }

  delete(vignette:Vignette) {
    if(!vignette.factured)
    {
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
          from:'vignette',
          data:vignette
        }
      },);
    }
  }

  openWindows(mode:ViewMode,vente?:Vignette){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudPompeComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        vente:vente
      },
    },);
  }

  setFactured(c: Vignette) {
    this._http.put(environment.api.url+"/vignette/factured",c).subscribe({
      next:()=>{
        this.utilsService.displaySucess("vignette modifiée avec success",'Vignette')
        this.search()
      }
    })
  }
}

export interface Vignette {
  id: number
  factured: boolean
  avecTimber: boolean
  montant_VIGNETTE: number
  prix_UNITAIRE: number
  remise: number
  produit?: string
  montant_NET: number
  nulero_BON: string
  matricule: string
  date_BON: string
  kilometrage: string
  quantite: number
  montant_BRUT: number
}
