import { Component, OnInit } from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {CustomerAccount} from "../../../../core/models/gestion-clients.model";
import {ActivatedRoute} from "@angular/router";
import {OperationFournisseur} from "../../../../core/models/inventaire.model";
import {GestionFournisseurService} from "../../services/gestion-fournisseur.service";
import {NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {
  DialogPrintCustomerStateComponent
} from "../../../gestion-clients/components/dialog-print-customer-state/dialog-print-customer-state.component";

@Component({
  selector: 'easy-station-compte-fournisseur',
  templateUrl: './compte-fournisseur.component.html',
  styleUrls: ['./compte-fournisseur.component.scss']
})
export class CompteFournisseurComponent implements OnInit {
  fournisseurId!: number
  public readonly DataStateEnum = DataStateEnum;
  data$: Observable<AppDataState<OperationFournisseur[]>> | null = null;
  account!: CustomerAccount;


  constructor(private service: GestionFournisseurService, private route: ActivatedRoute,
              private windowService:NbWindowService) {
  }

  ngOnInit(): void {
    this.fournisseurId = this.route.snapshot.params['id']
    this.loadData()
  }
  loadData() {
    this.data$ = this.service.getAllOperationByFournisseur(this.fournisseurId).pipe(
      map((response) => ({
        dataState: DataStateEnum.LOADED,
        data: response,
      })),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError((err) =>
        of({
          dataState: DataStateEnum.ERROR,
          errorMessage: err.message,
        })
      )
    );
  }
  elementPerPage:number= 6;
  settings = {
    class: 'table',
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: true,
    //hideSubHeader: true,
    columns: {
      date: {
        title: 'Date',
        width: "20%"
      },
      type: {
        title: 'Type',
        width: "20%"
      },
      montant: {
        title: 'Montant',
        width: "20%"
      },
      typePaiment: {
        title: 'Type de paiements',
        width: "20%"
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };

  openDialogDateRange() {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    const windowRef = this.windowService.open(DialogPrintCustomerStateComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      title:'Impression situation client',
      context: {
        fournisseurId: this.fournisseurId,
      },
    },);
  }
}
