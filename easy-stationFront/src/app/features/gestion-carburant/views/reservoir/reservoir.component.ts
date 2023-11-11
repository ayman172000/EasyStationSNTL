import { Component, OnInit } from '@angular/core';
import {ReservoirService} from "../../services/reservoir.service";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {UtilsService} from "../../../../core/services/utils.service";
import {PompeDTO, ReservoirDTO} from "../../../../core/models/gestion-carburant.model";
import {NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {CrudPompeComponent} from "../../components/crud-pompe/crud-pompe.component";
import {CrudReservoirComponent} from "../../components/crud-reservoir/crud-reservoir.component";

@Component({
  selector: 'easy-station-reservoir',
  templateUrl: './reservoir.component.html',
  styleUrls: ['./reservoir.component.scss']
})
export class ReservoirComponent implements OnInit {
  circleColor: string;
  fillPercentage: number;
  fillValue: number;
  data$!: Observable<AppDataState<ReservoirDTO[]>>
  errorMessage!: string;
  readonly view=ViewMode
  readonly DataStateEnum = DataStateEnum;

  constructor(private _service:ReservoirService,private utilsService:UtilsService,
              private windowService:NbWindowService) {
    // Faites votre test ici et assignez la couleur, le niveau de remplissage et la valeur en fonction du résultat
    const reservoirLevel = 70; // Niveau de réservoir (exemple: 70%)
    this.fillPercentage = reservoirLevel;
    this.fillValue = 500; // Exemple de valeur de remplissage
    this.circleColor = this.calculateCircleColor(reservoirLevel);
  }

  calculateCircleColor(level: number): string {
    if (level >= 80) {
      return 'green';
    } else if (level >= 50) {
      return 'orange';
    } else {
      return 'red';
    }
  }
  ngOnInit(): void {
    this.data$=this._service.getAllReservoirs().pipe(
      map(function (response) {
        return ({dataState: DataStateEnum.LOADED, data: response})
      }),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError(err => of({
        dataState: DataStateEnum.ERROR,
        errorMessage: err.error.message,
        this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      }))
    );
  }

  openWindow(mode:ViewMode,reservoir?:ReservoirDTO){
    const buttonsConfig:NbWindowControlButtonsConfig={
      minimize:false,
      maximize:false,
      fullScreen:false,
      close:false
    }
    const windowRef=this.windowService.open(CrudReservoirComponent, {
      hasBackdrop:true,
      closeOnEsc:true,
      buttons:buttonsConfig,
      closeOnBackdropClick:true,
      context: {
        viewMode: mode,
        reservoir:reservoir
      },
    },);
  }
}
