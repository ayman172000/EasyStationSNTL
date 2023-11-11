import {NgModule} from '@angular/core';
import {CommonModule} from '@angular/common';
import {PilotageComponent} from './views/pilotage/pilotage.component';
import {Chart, registerables} from 'node_modules/chart.js'
import {SharedModule} from "../../_shared/shared/shared.module";
import {NbButtonGroupModule, NbDatepickerModule, NbTabsetModule} from "@nebular/theme";
import {AnalyticsService} from "./services/analytics.service";
import {NbDateFnsDateModule} from "@nebular/date-fns";
import {NgChartsModule} from "ng2-charts";
import {ChartTotalControlComponent} from './components/box-total-control/chart-total-control.component';
import {LoadingSkeletonComponent} from './components/loading-skeleton/loading-skeleton.component';
import {ChartTotalAcceptedComponent} from './components/box-total-accepted/chart-total-accepted.component';
import {ChartTotalRejectedComponent} from './components/box-total-rejected/chart-total-rejected.component';
import {
  ProcessingTypeContainerComponent
} from './components/processing-type-container/processing-type-container.component';
import {BarChartComponent} from './components/bar-chart/bar-chart.component';
import {ProcessTableComponent} from './components/process-table/process-table.component';
import {UserTableComponent} from './components/user-table/user-table.component';
import {LineChartComponent} from "./components/line-chart/line-chart.component";
import { ChartTotalVenteServiceComponent } from './components/chart-total-vente-service/chart-total-vente-service.component';
import { ChartTotalVenteComponent } from './components/chart-total-vente/chart-total-vente.component';
import { BoxVenteCarburantLitreComponent } from './components/box-vente-carburant-litre/box-vente-carburant-litre.component';
import { PieChartVenteEmployeeComponent } from './components/pie-chart-vente-employee/pie-chart-vente-employee.component';
import { SortiePompesByPompesComponent } from './components/sortie-pompes-by-pompes/sortie-pompes-by-pompes.component';
import { CommandeByTypeComponent } from './components/commande-by-type/commande-by-type.component';

Chart.register(...registerables)


@NgModule({
    declarations: [
        PilotageComponent,
        ChartTotalControlComponent,
        LoadingSkeletonComponent,
        ChartTotalAcceptedComponent,
        ChartTotalRejectedComponent,
        ProcessingTypeContainerComponent,
        BarChartComponent,
        ProcessTableComponent,
        UserTableComponent,
        LineChartComponent,
        ChartTotalVenteServiceComponent,
        ChartTotalVenteComponent,
        BoxVenteCarburantLitreComponent,
        PieChartVenteEmployeeComponent,
        SortiePompesByPompesComponent,
        CommandeByTypeComponent
    ],
  imports: [
    CommonModule,
    SharedModule,
    NbButtonGroupModule,
    NbDateFnsDateModule,
    NgChartsModule,
    NbDatepickerModule.forRoot(),
    NbTabsetModule,
  ],
    exports: [
        LoadingSkeletonComponent
    ],
    providers: [
        AnalyticsService,
        PilotageComponent
    ]
})
export class AuditPilotageModule {
}
