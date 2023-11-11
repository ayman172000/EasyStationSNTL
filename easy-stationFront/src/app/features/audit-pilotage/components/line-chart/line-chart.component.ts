import {Component, ElementRef, Input, OnChanges, SimpleChanges, ViewChild} from '@angular/core';
import {Chart, ChartConfiguration, ChartType} from 'chart.js';
import {default as Annotation} from "chartjs-plugin-annotation";
import html2canvas from "html2canvas";
import {endOfMonth, endOfWeek, endOfYear, startOfMonth, startOfWeek, startOfYear} from "date-fns";
import {BaseChartDirective} from "ng2-charts";

@Component({
  selector: 'easyy-station-line-chart',
  templateUrl: './line-chart.component.html',
  styleUrls: ['./line-chart.component.scss']
})
export class LineChartComponent implements OnChanges {

  @ViewChild("screen") screen!: ElementRef;
  @ViewChild("canvas") canvas!: ElementRef;
  @ViewChild("downloadLink") downloadLink!: ElementRef;

  @Input()
  periodRange: 'dd' | 'MM' | 'quarter' | 'yyyy' = 'MM';
  dateAxis = [];
  loadingData: number[] = [];

  dateFrom = new Date();
  dateTo = new Date();
  loading!: boolean;

  constructor() {
    Chart.register(Annotation)
  }

  ngOnChanges(changes: SimpleChanges) {

  }

  public lineChartData: ChartConfiguration['data'] = {
    datasets: [
      {
        data: [27, 12, 56, 33, 19, 42, 9, 74, 61, 38, 87, 52, 16, 65, 23, 48, 34, 81, 59, 43, 29, 68, 14, 37, 62, 88, 76, 21, 46, 31],
        label: 'F.Accepter',
        backgroundColor: 'transparent',
        borderColor: 'rgba(119,26,87,.9)',
        hoverBackgroundColor: 'rgba(119,26,87,1)',
        hoverBorderColor: 'transparent',
        pointBackgroundColor: 'rgba(119,26,87,1)',
        pointBorderColor: '#fff',
        pointHoverBackgroundColor: '#fff',
        pointHoverBorderColor: 'rgba(119,26,87,0.8)',
        pointRadius: 0,
      },
      {
        data: [83, 29, 62, 42, 77, 51, 94, 11, 66, 37, 89, 19, 72, 57, 14, 96, 45, 22, 78, 64, 91, 33, 75, 49, 26, 71, 53, 87, 38, 68],
        label: 'F.Rejeter',
        backgroundColor: 'transparent',
        borderColor: 'rgba(227,91,63,.9)',
        hoverBackgroundColor: 'rgba(227,91,63,1)',
        hoverBorderColor: 'transparent',
        pointBackgroundColor: 'rgba(227,91,63,1)',
        pointBorderColor: '#fff',
        pointHoverBackgroundColor: '#fff',
        pointHoverBorderColor: 'rgba(227,91,63,0.8)',
        pointRadius: 0,
      }
    ],
    labels: ['1', '2', '3', '4', '5', '6', '7', '8', '9', '10', '11', '12', '13', '14', '15', '16', '17', '18', '19', '20', '21', '22', '23', '24', '25', '26', '27', '28', '29', '30']
  };

  public lineChartOptions: ChartConfiguration['options'] = {
    elements: {
      line: {
        tension: 0.2,
      }
    },
    scales: {
      x: {
        grid: {
          display: true,
        },
        backgroundColor: '#FFF',
        border: {
          color: '#F8F9FA'
        },
      },
      y: {
        backgroundColor: '#FFF',
        border: {
          color: '#F8F9FA'
        },

        ticks: {
          display: true,
        },
        grid: {

          display: false,

        }
      }
    },
    responsive: true,
    plugins: {
      legend: {
        labels: {
          usePointStyle: true,
          pointStyle: 'circle',
          boxWidth: 10,
          boxHeight: 10,
          font: {
            weight: 'bold'
          }
        },
        display: true
      },
    },
  };

  public barChartType: ChartType = 'line';
  @ViewChild(BaseChartDirective) chart?: BaseChartDirective;

  downloadImage() {

    html2canvas(this.screen.nativeElement).then(canvas => {
      this.canvas.nativeElement.src = canvas.toDataURL();
      this.downloadLink.nativeElement.href = canvas.toDataURL("image/png");
      this.downloadLink.nativeElement.download = "bar-chart.png";
      this.downloadLink.nativeElement.click();
    });
  }

}
