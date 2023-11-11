import {Component, OnInit} from '@angular/core';
import {GestionClientsService} from "../../services/gestion-clients.service";
import {ActivatedRoute} from "@angular/router";
import {CustomerAccount, OperationCustomerAccount} from "../../../../core/models/gestion-clients.model";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {DialogPrintCustomerStateComponent} from "../dialog-print-customer-state/dialog-print-customer-state.component";

@Component({
  selector: 'easy-station-comptes-clients',
  templateUrl: './comptes-clients.component.html',
  styleUrls: ['./comptes-clients.component.scss']
})
export class ComptesClientsComponent implements OnInit {
  clientId!: number
  public readonly DataStateEnum = DataStateEnum;
  data$: Observable<AppDataState<OperationCustomerAccount[]>> | null = null;
  account!: CustomerAccount;


  constructor(private service: GestionClientsService, private route: ActivatedRoute,
              private windowService:NbWindowService) {

  }


  ngOnInit(): void {
    this.clientId = this.route.snapshot.params['id']
    this.loadData()
    this.loadAccount(this.clientId)
  }
  loadAccount(clientId:number)
  {
    this.service.getAccountByClient(clientId).subscribe(data=>{
      this.account=data[0]
    })
  }
  loadData() {
    this.data$ = this.service.getAllOperationAccountByClient(this.clientId).pipe(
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
      dateOperation: {
        title: 'Date',
        width: "20%"
      },
      typeOperation: {
        title: 'Type',
        width: "20%"
      },
      montant: {
        title: 'Montant',
        width: "20%"
      },
      typePaiement: {
        title: 'Type de paiements',
        width: "20%"
      },
      description: {
        title: 'Description',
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
        clientId: this.clientId,
      },
    },);
  }
}


