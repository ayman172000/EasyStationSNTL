import {Component, ElementRef, Input, OnChanges, SimpleChanges, ViewChild} from '@angular/core';
import {Chart, ChartConfiguration, ChartData, ChartType} from 'chart.js';
import {default as Annotation} from "chartjs-plugin-annotation";
import html2canvas from "html2canvas";
import {BaseChartDirective} from "ng2-charts";
import {UtilsService} from "../../../../core/services/utils.service";
import {
  VenteByEmployee,
  VenteByPaiments,
} from "../../views/pilotage/pilotage.component";


@Component({
  selector: 'easyy-station-bar-chart',
  templateUrl: './bar-chart.component.html',
  styleUrls: ['./bar-chart.component.scss']
})
export class BarChartComponent implements OnChanges {
  @ViewChild("screen") screen!: ElementRef;
  @ViewChild("canvas") canvas!: ElementRef;
  @ViewChild("downloadLink") downloadLink!: ElementRef;

  @Input()
  venteByType!: VenteByPaiments[];
  @Input()
  periodRange: 'dd' | 'MM' | 'quarter' | 'yyyy' = 'MM';
  @Input() venteByEmployee!:VenteByEmployee[]
  loadingData: number[] = [];
  loadingPieData: number[] = [];
  loadingLabesl: string[] = [];
  loadingPieLabesl: string[] = [];
  loading!: boolean;
  pieChartData!:ChartData
  barChartData!:ChartData

  constructor(private utilsService: UtilsService) {
    Chart.register(Annotation)
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes.venteByType || changes.venteByEmployee) {
      this.onSubmit();
    }
  }



  public barChartOptions: ChartConfiguration['options'] = {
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
        // backgroundColor: '#F8F9FA',
        // border: {
        //   color: '#F8F9FA'
        // },
      },
      y: {
        // backgroundColor: '#F8F9FA',
        // border: {
        //   color: '#F8F9FA'
        // },

        ticks: {
          display: true,
        },
        grid: {

          display: true,

        }
      }
    },

    plugins: {
      legend: {display: false},
    }
  };

  public barChartType: ChartType = 'bar';


  public pieChartOptions: ChartConfiguration['options'] = {
    responsive:true,
    plugins: {
      legend: {
        display:true,
        position: 'top'
      }
    }
  };

  public pieChartType: ChartType = 'doughnut';

  updatePieChart()
  {
    this.pieChartData={
      labels: this.loadingPieLabesl,
      datasets: [
        {
          data:this.loadingPieData,
          backgroundColor: ["#E35B3F","#771A57","#DC3554"],
          hoverBackgroundColor: ["#E35B3F","#771A57","#DC3554"],
          borderColor: ["#E35B3F","#771A57","#DC3554"],
        }
      ]
    }
  }

  updateBarChart(){
  this.barChartData = {
      datasets: [
        {
          data: this.loadingData,
          backgroundColor: 'rgba(119,26,87,.9)',
          borderColor: 'transparent',
          hoverBackgroundColor: 'rgba(119,26,87,1)',
          hoverBorderColor: 'transparent',
          fill: 'origin',
          barThickness: 10,
        }
      ],
      labels: this.loadingLabesl
    };
  }



  downloadImage() {

    html2canvas(this.screen.nativeElement).then(canvas => {
      this.canvas.nativeElement.src = canvas.toDataURL();
      this.downloadLink.nativeElement.href = canvas.toDataURL("image/png");
      this.downloadLink.nativeElement.download = "bar-chart.png";
      this.downloadLink.nativeElement.click();
    });
  }



  onSubmit() {
      this.loadingLabesl = []
      this.loadingData = []
      this.venteByType.map(data => {
        //if (!this.loadingData.includes(data.total) && !this.loadingLabesl.includes(data.nom)) {
          this.loadingData.push(data.montant)
          this.loadingLabesl.push(data.typePaiment)
        //}
      })
    this.loadingPieData = []
    this.loadingPieLabesl = []
    this.venteByEmployee.map(data => {
      //if (!this.loadingPieData.includes(data.total) && !this.loadingPieLabesl.includes(data.nom + ' ' + data.prenom)) {
        this.loadingPieLabesl.push(data.nom + ' ' + data.prenom)
        this.loadingPieData.push(data.total)
      //}
    })
    this.updateBarChart()
    this.updatePieChart();
  }
}
