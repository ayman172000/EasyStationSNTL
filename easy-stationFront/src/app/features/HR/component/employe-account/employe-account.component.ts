import { Component, OnInit } from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {OperationCustomerAccount} from "../../../../core/models/gestion-clients.model";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {ActivatedRoute} from "@angular/router";
import {OperationEmployeAccount} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../service/gestion-employe.service";

@Component({
  selector: 'easy-station-employe-account',
  templateUrl: './employe-account.component.html',
  styleUrls: ['./employe-account.component.scss']
})
export class EmployeAccountComponent implements OnInit {

  employeId!: number
  public readonly DataStateEnum = DataStateEnum;
  data$: Observable<AppDataState<OperationEmployeAccount[]>> | null = null;


  constructor(private service:GestionEmployeService , private route: ActivatedRoute) {
  }

  ngOnInit(): void {
    this.employeId = this.route.snapshot.params['id']
    this.loadData()
  }

  loadData() {
    this.data$ = this.service.getAllOperationAccountByEmploye(this.employeId).pipe(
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

}
