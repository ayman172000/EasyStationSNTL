import {Component, Input, SimpleChanges, ViewChild} from '@angular/core';
import {Chart, ChartConfiguration, ChartType} from 'chart.js';

import {default as Annotation} from 'chartjs-plugin-annotation';
import {BaseChartDirective} from "ng2-charts";

@Component({
  selector: 'easyy-station-chart-total-rejected',
  templateUrl: './chart-total-rejected.component.html',
  styleUrls: ['./chart-total-rejected.component.scss']
})
export class ChartTotalRejectedComponent {
  @Input()
  getAttachmentCountCurrent: any[] = [];
  @Input()
  getAttachmentCountPrevious: any[] = [];

  rejectedCount: number = 0;
  percentChange: number = 0;

  constructor() {
    Chart.register(Annotation)
  }

  ngOnChanges(changes: SimpleChanges) {
    this.randomize();
    this.rejectedCount = this.countRejectedStatus(this.getAttachmentCountCurrent);
    const rejectedCountPrev = this.countRejectedStatus(this.getAttachmentCountPrevious);
    this.percentChange = (this.rejectedCount - rejectedCountPrev) / rejectedCountPrev === Infinity ? 1 : (this.rejectedCount - rejectedCountPrev) / rejectedCountPrev;
  }

  public lineChartData: ChartConfiguration['data'] = {
    datasets: [
      {
        data: [],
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
            gradient.addColorStop(.7, 'rgba(220,53,69,0.8)');
            gradient.addColorStop(1, 'rgba(220,53,69,1)');
          }
          return gradient
        },
        borderColor: 'rgba(227,91,63,1)',
        pointBackgroundColor: 'rgba(227,91,63,1)',
        pointBorderColor: '#fff',
        pointHoverBackgroundColor: '#fff',
        pointHoverBorderColor: 'rgba(227,91,63,0.8)',
        borderWidth: 2,
        pointRadius: 0,
        fill: 'origin',
      }
    ],
    labels: ['', '', '', '', '', '', ''],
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

  countRejectedStatus(attachmentCount: any[]): number {
    let count = 0;
    attachmentCount.forEach((item) => {
      if (item.status === "REJECTED") {
        count++;
      }
    });

    return count;
  }
}
