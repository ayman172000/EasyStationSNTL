import {Component, Input, OnChanges, OnInit, SimpleChanges, ViewChild} from '@angular/core';
import {VenteCarburantAnalytics, VenteServiceAnalytics} from "../../views/pilotage/pilotage.component";
import {Chart, ChartConfiguration, ChartType} from "chart.js";
import {default as Annotation} from "chartjs-plugin-annotation";
import {BaseChartDirective} from "ng2-charts";

@Component({
  selector: 'easy-station-chart-total-vente',
  templateUrl: './chart-total-vente.component.html',
  styleUrls: ['./chart-total-vente.component.scss']
})
export class ChartTotalVenteComponent implements OnChanges{

  @Input()
  venteServiceCurant!: VenteServiceAnalytics[]
  @Input()
  venteServicePrevious!: VenteServiceAnalytics[]
  @Input()
  venteCarburantCurant!:VenteCarburantAnalytics[]
  @Input()
  venteCarburanPrevious!:VenteCarburantAnalytics[]
  controlCount: number = 0;
  percentChange: number = 0;
  constructor() {
    Chart.register(Annotation)
  }

  ngOnChanges(changes: SimpleChanges) {
    this.randomize();
    let totalCarburant=0
    let totalService=0
    this.venteCarburantCurant.map(data=>{
      if(data.montantDH)
      {
        totalCarburant+=data.montantDH
      }
    })
    this.venteServiceCurant.map(data=>{
      if(data.mantant)
        totalService+=data.mantant
    })
    this.controlCount=totalCarburant+totalService
    const controlCountPrev = this.venteCarburanPrevious.length;
    this.percentChange = (this.controlCount - controlCountPrev) / controlCountPrev === Infinity ? 1 : (this.controlCount - controlCountPrev) / controlCountPrev;
  }

  public lineChartData: ChartConfiguration['data'] = {
    datasets: [
      {
        data: [65, 59, 80, 81, 56, 55, 40],
        // label: 'Series A',
        backgroundColor: function (context: any) {
          const chart = context.chart;
          const {ctx, chartArea} = chart;
          if (!chartArea) {
            return;
          }
          let width, height, gradient;
          const chartWidth = chartArea.right - chartArea.left;
          const chartHeight = chartArea.bottom - chartArea.top;
          if (!gradient || width !== chartWidth || height !== chartHeight) {
            width = chartWidth;
            height = chartHeight;
            gradient = ctx.createLinearGradient(0, chartArea.bottom, 0, chartArea.top);
            gradient.addColorStop(0, 'rgba(255,255,255,.3)');
            gradient.addColorStop(.7, 'rgba(119,26,87,.8)');
            gradient.addColorStop(1, 'rgba(119,26,87,1)');
          }
          return gradient
        },
        borderColor: 'rgba(119,26,87,1)',
        pointBackgroundColor: 'rgba(119,26,87,1)',
        pointBorderColor: '#fff',
        pointRadius: 0,
        pointHoverBackgroundColor: '#fff',
        pointHoverBorderColor: 'rgba(119,26,87,0.8)',
        borderWidth: 2,
        fill: 'origin',
      }
    ],
    labels: ['', '', '', '', '', '', '']
  };

  public lineChartOptions: ChartConfiguration['options'] = {
    elements: {
      line: {
        tension: 0
      }
    },
    scales: {
      x: {
        grid: {
          display: false
        },
        backgroundColor: '#F8F9FA',
        border: {
          color: '#F8F9FA'
        },
      },
      y: {
        backgroundColor: '#F8F9FA',
        border: {
          color: '#F8F9FA'
        },

        ticks: {
          display: false,
        },
        grid: {

          display: false,

        }
      }
    },

    plugins: {
      legend: {display: false},
    }
  };

  public lineChartType: ChartType = 'line';
  @ViewChild(BaseChartDirective) chart?: BaseChartDirective;

  private static generateNumber(i: number): number {
    return Math.floor(Math.random() * (i < 2 ? 100 : 1000) + 1);
  }

  public randomize(): void {
    this.lineChartData.datasets[0].data = this.generateRandomNumbers();
    this.chart?.update();
  }


  generateRandomNumbers(): number[] {
    const randomNumbers: number[] = [];
    const min = 1;
    const max = 40;

    for (let i = 0; i < 7; i++) {
      const randomNumber = Math.floor(Math.random() * (max - min + 1)) + min;
      randomNumbers.push(randomNumber);
    }

    return randomNumbers;
  }

}

