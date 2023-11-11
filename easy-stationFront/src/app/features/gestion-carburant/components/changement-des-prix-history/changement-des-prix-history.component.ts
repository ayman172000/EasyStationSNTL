import { Component, OnInit } from '@angular/core';
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {ChangementDesPrixCarburantResponse} from "../../../../core/models/gestion-carburant.model";
import {CarburantService} from "../../services/carburant.service";
import {UtilsService} from "../../../../core/services/utils.service";

@Component({
  selector: 'easy-station-changement-des-prix-history',
  templateUrl: './changement-des-prix-history.component.html',
  styleUrls: ['./changement-des-prix-history.component.scss']
})
export class ChangementDesPrixHistoryComponent implements OnInit {
  data$!: Observable<AppDataState<ChangementDesPrixCarburantResponse[]>>
  elementPerPage: number=5;
  constructor(private service:CarburantService,private utilsService:UtilsService) { }

  ngOnInit(): void {
    this.data$=this.service.getAllCahngementPrix().pipe(
      map(response => {
        return ({dataState: DataStateEnum.LOADED, data: response})
      }),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError(err => of({
        dataState: DataStateEnum.ERROR,
        errorMessage: err.message,
        this: this.utilsService.displayError('Une erreur technique est survenue'+'\n\n'+err.error.error, "Erreur")
      }))
    );
  }

  readonly DataStateEnum = DataStateEnum;
  setting= {
    pager: {
      display: true,
      perPage: this.elementPerPage,
    },
    actions: false,
    //hideSubHeader: true,
    columns: {
      date: {
        title: 'Date',
        class: 'custom-column'
      },
      carburant: {
        title: "Carburant",
      },
      lastPrice: {
        title: 'Ancien Prix',
      },
      curretPrice: {
        title: 'Prix courant',
      },
    },
    noDataMessage: 'Aucune donnée disponible',
    attr: {
      class: 'ng2-smart'
    },
  };

  onElementPerPageChange($event: any) {
    this.elementPerPage=$event
  }
}
