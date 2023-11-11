import {Component, Input, OnChanges, OnInit, SimpleChanges, ViewChild} from '@angular/core';
import {Chart, ChartConfiguration, ChartType} from 'chart.js';
import {BaseChartDirective} from "ng2-charts";
import Annotation from "chartjs-plugin-annotation";
import {VenteCarburantAnalytics, VenteServiceAnalytics} from "../../views/pilotage/pilotage.component";
import _default from "chart.js/dist/plugins/plugin.tooltip";
import numbers = _default.defaults.animations.numbers;

@Component({
  selector: 'easy-station-pie-chart-vente-employee',
  templateUrl: './pie-chart-vente-employee.component.html',
  styleUrls: ['./pie-chart-vente-employee.component.scss']
})
export class PieChartVenteEmployeeComponent implements OnChanges {

  @Input() venteService!:VenteServiceAnalytics[]
  @Input() venteCarburant!:VenteCarburantAnalytics[]
  @Input() type!:string
  loadingPieData:number[]=[]
  loadingPieLabesl:string[]=[]

  public pieChartType: ChartType = 'pie';
  constructor() {
    Chart.register(Annotation)
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes.loadingPieData || changes.loadingPieLabesl) {
      this.onSubmit();
    }
  }

  public pieChartData: ChartConfiguration['data'] = {
    datasets: [
      {
        data: this.loadingPieData, // Remplacez ces valeurs par vos propres données
        //backgroundColor: 'rgba(119,26,87,.9)',
        borderColor: 'transparent',
        hoverBackgroundColor: 'rgba(119,26,87,1)',
        hoverBorderColor: 'transparent',
        borderWidth: 1
      }
    ],
    labels: this.loadingPieLabesl // Remplacez ces libellés par les vôtres
  };

  public pieChartOptions: ChartConfiguration['options'] = {
    plugins: {
      legend: {
        position: 'top' // Changez la position de la légende si nécessaire
      }
    }
  };

  @ViewChild(BaseChartDirective) chart?: BaseChartDirective;


  onSubmit() {
    if (this.type === 'From_Carburant') {
      this.venteCarburant.map(data => {
        if (data.qteEnL) {
          this.loadingPieData.push(data.qteEnL)
          this.loadingPieLabesl.push(data.pompisteFirstName + ' ' + data.pompisteLastName)
        }
      })
      this.initChart();
    } else if (this.type === 'From_Operation_Service') {
      this.venteService.map(data => {
        if (data.mantant) {
          this.loadingPieData.push(data.mantant)
          this.loadingPieLabesl.push(data.nomOperateut + ' ' + data.prenomOperateur)
        }
      })
    }
  }

  initChart() {
    this.pieChartData.labels=this.loadingPieLabesl
    this.pieChartData.datasets[0].data=this.loadingPieData
    this.chart?.update();
  }

}
