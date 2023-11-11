import { Component, OnInit } from '@angular/core';
import {StockDepotService} from "../../../../features/inventaire/services/stock-depot.service";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {UtilsService} from "../../../../core/services/utils.service";
import {StockResponse} from "../../../../core/models/inventoty.model";
import {FicheVenteService} from "../../../../features/ventes/services/fiche-vente.service";
import {FicheResponse} from "../../../../core/models/ventes";
import {ActionFicheComponent} from "./compoenets/action-fiche/action-fiche.component";
import {
  CompteClientPlafon,
  GestionClientsService
} from "../../../../features/gestion-clients/services/gestion-clients.service";
import {HttpClient} from "@angular/common/http";

@Component({
  selector: 'easy-station-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss']
})
export class HomeComponent implements OnInit {

  repture$!:Observable<AppDataState<StockResponse[]>>
  reptureCarburant$!:CarburantEnRepture[]
  plafonCompte!:CompteClientPlafon[]
  fiche$!:Observable<AppDataState<FicheResponse[]>>
  loading: boolean=false;
  readonly DataStateEnum = DataStateEnum;
  elementPerPage:number=3;
  stockCarburant!: number;
  stockHuilePiece!: number;
  commandeCount!: number;
  sumClientDebiteur!: number;
  sumClientCriditeur!: number;
  situationFournisseur!: number;
  constructor(private stockService:StockDepotService,
              private utilsService:UtilsService,
              private cientService:GestionClientsService,
              private http:HttpClient,
              private venteService:FicheVenteService) { }

  settingRepture= {
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      designation: {
        title: 'Designation',
      },
      depot: {
        title: "Depot",
      },
      qte: {
        title: 'Quantite',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingReptureCarburant= {
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      carburant: {
        title: 'Carburant',
      },
      reservoir: {
        title: "Reservoir",
      },
      qte: {
        title: 'Quantite',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };

  settingFiche= {
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      date: {
        title: 'date',
      },
      actions: {
        title: 'Actions',
        type: 'custom',
        renderComponent: ActionFicheComponent,
        filter: false,
        sort: false,
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };
  settingPlafon= {
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      client: {
        title: 'Client',
      },
      plafon: {
        title: 'Plafon',
      },
      credit: {
        title: 'Credit',
      },
      debit: {
        title: 'Debit',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };

  ngOnInit() {
    this.cientService.getSumClientDebiteur().subscribe({
      next:(data=>{
        this.sumClientDebiteur=data
      }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.cientService.getSumClientCriditeur().subscribe({
      next:(data=>{
        this.sumClientCriditeur=data
      }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.stockService.getStockCarburant().subscribe({
      next:(data=>{
        this.stockCarburant=data
      }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.stockService.getStockHuilePieces().subscribe({
      next:(data=>{
        this.stockHuilePiece=data
      }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.stockService.getCommandeEnCoursCount().subscribe({
      next:(data=>{
        this.commandeCount=data
      }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.stockService.situationfournisseur().subscribe({
      next:(data=>{
        this.situationFournisseur=data
      }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.repture$=this.stockService.getListProductInRepture().pipe(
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
    this.stockService.getCarburanteEnRepture().subscribe({
      next:(data=>{
        this.reptureCarburant$=data
        }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.cientService.getComptePlafonAnalytics().subscribe({
      next:(data=>{
        this.plafonCompte=data
      }),error:(err=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      })
    })
    this.fiche$=this.venteService.getAll().pipe(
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


  openPdf() {
    this.generatePdf().subscribe((pdfBlob) => {
      const blobUrl = window.URL.createObjectURL(pdfBlob);
      window.open(blobUrl, '_blank');
    });
  }


  generatePdf(): Observable<Blob> {
    const options = { responseType: 'blob' as 'json' };
    return this.http.get<Blob>('http://localhost:9090/generate-pdf', options);
  }
}

export interface CarburantEnRepture {
  reservoir:string
  carburant:string
  qte:number
}
