import {Component, OnInit} from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {Depot, Stock} from "../../../../core/models/inventaire.model";
import {StockDepotService} from "../../services/stock-depot.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {Router} from "@angular/router";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FournisseurDTO} from "../../../../core/models/inventoty.model";
import {NbWindowControlButtonsConfig, NbWindowService} from "@nebular/theme";
import {CrudFournisseurComponent} from "../../components/crud-fournisseur/crud-fournisseur.component";
import {CrudDepotComponent} from "../../components/crud-depot/crud-depot.component";
import {Alignment} from "pdfmake/interfaces";
import {ApplicationServiceService} from "../../../Parametre/services/application-service.service";
const pdfMake = require('pdfmake/build/pdfmake.js');
import * as pdfFonts from 'pdfmake/build/vfs_fonts';
import {applicationConst} from "../../../../core/models/parametre";
(<any>pdfMake).vfs = pdfFonts.pdfMake.vfs;

@Component({
  selector: 'easy-station-gestion-stock-depot',
  templateUrl: './gestion-stock-depot.component.html',
  styleUrls: ['./gestion-stock-depot.component.scss']
})
export class GestionStockDepotComponent implements OnInit {

  data$!: Observable<AppDataState<Depot[]>>
  readonly DataStateEnum = DataStateEnum;
  const!: applicationConst;

  constructor(private service: StockDepotService, private utilsService: UtilsService,
              private router: Router, private windowService: NbWindowService,
              private serviceApplication:ApplicationServiceService) {
  }

  ngOnInit(): void {
    this.data$ = this.service.getAllDepot().pipe(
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

  goToStock(depotId: number) {
    this.router.navigateByUrl("stocks/depots/" + depotId)
  }

  onAddDepot() {
    this.openWindows(ViewMode.ADD)
  }

  openWindows(mode: ViewMode, depot?: Depot) {
    const buttonsConfig: NbWindowControlButtonsConfig = {
      minimize: false,
      maximize: false,
      fullScreen: false,
      close: false
    }
    this.windowService.open(CrudDepotComponent, {
      hasBackdrop: true,
      closeOnEsc: true,
      buttons: buttonsConfig,
      closeOnBackdropClick: true,
      context: {
        viewMode: mode,
        depot: depot
      },
      title:mode==ViewMode.ADD? 'Ajouter un depot':'Modifier un depot'
    },);
  }


}
