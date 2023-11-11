import {Component, OnInit} from '@angular/core';
import {NbCalendarRange, NbDateService} from "@nebular/theme";
import {AnalyticsService} from "../../services/analytics.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {
  endOfMonth,
  endOfQuarter,
  endOfWeek,
  endOfYear,
  startOfMonth,
  startOfQuarter,
  startOfWeek,
  startOfYear,
  subQuarters,
  subYears
} from "date-fns";
import {FormBuilder} from "@angular/forms";
import {finalize, forkJoin,Subscription} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";

@Component({
  selector: 'easyy-station-pilotage',
  templateUrl: './pilotage.component.html',
  styleUrls: ['./pilotage.component.scss']
})
export class PilotageComponent implements OnInit {
  formSubscription?: Subscription;
  readonly DataStateEnum = DataStateEnum;
  listProcess$: AppDataState<any[]> | null = null;

  getAttachmentCountCurrent: any[] = [];
  getAttachmentCountPrevious: any[] = [];
  getUsersRequestsCount: any[] = [];

  venteCarburantCurant: VenteCarburantAnalytics[] = []
  venteCarburanPrevious: VenteCarburantAnalytics[] = []

  venteServiceCurant: VenteServiceAnalytics[] = []
  venteServicePrevious: VenteServiceAnalytics[] = []

  venteByTypePaiement: VenteByPaiments[]=[];
  venteByEmployee: VenteByEmployee[]=[];
  venteCarburantByTypeCourant: VenteCarburantByType[]=[];
  venteCarburantByTypePrevious: VenteCarburantByType[]=[];
  sortiePompeByPompe:SortiePompeByPompe[]=[];
  commandeByTypeCount:CommandeByTypeCount[]=[];


  loading = false
  maxDateRange!: Date;
  periodRange: 'dd' | 'MM' | 'quarter' | 'yyyy' = 'MM';

  dateFrom = new Date();
  dateTo = new Date();
  datePreFrom = new Date();
  datePreTo = new Date();
  processUuid?: string;
  selectedType:string="From_Carburant";







  constructor(
    protected dateService: NbDateService<Date>,
    private analyticsService: AnalyticsService,
    private utilsService: UtilsService,
    private fb: FormBuilder
  ) {
    this.maxDateRange = this.dateService.addDay(this.dateService.today(), 0);
  }

  ngOnInit() {
    //this.getProcessByUser();
    this.forkJoinData()
  }

  onSubmit(value: any) {
    this.resetAllValues();
    this.periodRange = value.toString();

    switch (this.periodRange) {
      case 'dd': {
        this.dateFrom = startOfWeek(new Date(), {weekStartsOn: 1});
        this.dateTo = endOfWeek(new Date());
        this.datePreFrom = startOfWeek(new Date());
        this.datePreFrom.setDate(this.datePreFrom.getDate() - 6);
        this.datePreTo = endOfWeek(this.datePreFrom);
        this.forkJoinData()
        break;
      }
      case 'MM': {
        this.dateFrom = startOfMonth(new Date());
        this.dateTo = endOfMonth(new Date());
        this.datePreFrom = startOfMonth(new Date());
        this.datePreFrom.setMonth(this.datePreFrom.getMonth() - 1);
        this.datePreTo = endOfMonth(this.datePreFrom);
        this.forkJoinData()
        break;
      }
      case 'quarter': {
        this.dateFrom = startOfQuarter(new Date());
        this.dateTo = endOfQuarter(new Date());
        this.datePreFrom = startOfQuarter(subQuarters(new Date(), 0));
        this.datePreTo = endOfQuarter(this.datePreFrom);
        this.datePreFrom.setMonth(this.datePreFrom.getMonth() - 3);
        this.datePreTo.setMonth(this.datePreTo.getMonth() - 3);
        this.forkJoinData()
        break;
      }
      case 'yyyy': {
        this.dateFrom = startOfYear(new Date());
        this.dateTo = endOfYear(new Date());
        this.datePreFrom = startOfYear(subYears(new Date(), 1));
        this.datePreTo = this.datePreTo = endOfYear(this.datePreFrom);
        this.forkJoinData()
        break;
      }
    }
  }

  resetAllValues() {
    this.dateTo = new Date();
    this.dateFrom = new Date();
    this.datePreFrom = new Date();
    this.datePreTo = new Date();
  }

  fetchByRange(event: NbCalendarRange<Date>) {
    this.resetAllValues();
    if (event.start && event.end) {
      this.dateFrom = event.start;
      this.dateTo = event.end;
      this.forkJoinData();
    }
  }


  getProcessByUser() {
    // this.formSubscription = this.gestionReferentielsService.getProcessByUser().pipe(
    //   map(response => {
    //     return ({dataState: DataStateEnum.LOADED, data: response})
    //   }),
    //   startWith({dataState: DataStateEnum.LOADING}),
    //   catchError(err => of({
    //     dataState: DataStateEnum.ERROR,
    //     errorMessage: err.message,
    //     this: this.utilsService.displayError('Une erreur technique est survenue', 'Erreur'),
    //   }))).subscribe((appState) => {
    //     this.listProcess$ = appState;
    //   }
    // );
  }

  forkJoinData(fw?:string) {
    this.loading = true
    const dateDemandePrevFrom = this.utilsService.formatDate(this.datePreFrom, "yyyy-MM-dd'T'HH:mm:ss");
    const dateDemandePrevTo = this.utilsService.formatDate(this.datePreTo, "yyyy-MM-dd'T'HH:mm:ss");

    const dateDemandeFrom = this.utilsService.formatDate(this.dateFrom, "yyyy-MM-dd'T'HH:mm:ss");
    const dateDemandeTo = this.utilsService.formatDate(this.dateTo, "yyyy-MM-dd'T'HH:mm:ss");

    const venteCarburant = this.analyticsService.getTotalVenteCarburant(dateDemandeFrom, dateDemandeTo);
    const venteCarburanPrevious = this.analyticsService.getTotalVenteCarburant(dateDemandePrevFrom, dateDemandePrevTo);
    const venteService = this.analyticsService.getTotalVenteService(dateDemandeFrom, dateDemandeTo);
    const venteServicePrevious = this.analyticsService.getTotalVenteService(dateDemandePrevFrom, dateDemandePrevTo);
    const venteByTypePaiement = this.analyticsService.getVenteByTypePaiement(dateDemandeFrom, dateDemandeTo,fw!=null?fw:'From_Carburant');
    const venteByEmployee = this.analyticsService.getVenteByEmployee(dateDemandeFrom, dateDemandeTo,fw!=null?fw:'From_Carburant');
    const venteByTypeCourant = this.analyticsService.getVenteCarburantByType(dateDemandeFrom, dateDemandeTo);
    const venteByTypePrevious = this.analyticsService.getVenteCarburantByType(dateDemandePrevFrom, dateDemandePrevTo);
    const sortiePompeByPompe = this.analyticsService.getSortiePompeByPompe(dateDemandeFrom, dateDemandeTo);
    const commandeByTypeCount = this.analyticsService.getCommandeByTypeCount(dateDemandeFrom, dateDemandeTo);


    forkJoin([venteCarburant, venteCarburanPrevious,venteService,
      venteServicePrevious,venteByTypePaiement,venteByEmployee,
      venteByTypeCourant,venteByTypePrevious,sortiePompeByPompe,commandeByTypeCount
    ]).pipe(
      finalize(() => this.loading = false)
    ).subscribe((result) => {
      this.venteCarburantCurant = result[0];
      this.venteCarburanPrevious = result[1];
      this.venteServiceCurant = result[2];
      this.venteServicePrevious = result[3];
      this.venteByTypePaiement = result[4];
      this.venteByEmployee = result[5];
      this.venteCarburantByTypeCourant = result[6];
      this.venteCarburantByTypePrevious = result[7];
      this.sortiePompeByPompe = result[8];
      this.commandeByTypeCount = result[9];
    })
  }


  onChangeTypeVente($event: any) {
    this.selectedType=$event
    this.forkJoinData($event)
  }


}

export interface VenteCarburantAnalytics {
  produitDesignation: string;
  pompisteLastName: string;
  pompisteFirstName: string;
  qteEnL: number | null;
  montantDH: number | null;
}

export interface VenteServiceAnalytics {
  mantant: number
  nomOperateut: string
  prenomOperateur: string
}

export interface VenteByPaiments {
  typePaiment: string
  montant: number
}

export interface VenteByEmployee {
  nom: string;
  prenom: string;
  total: number;
}

export interface VenteCarburantByType
{
  type:string
  total:number
}

export interface SortiePompeByPompe{
  pompe:string
  total:number
}

export interface CommandeByTypeCount{
  type:string
  count:number
}
