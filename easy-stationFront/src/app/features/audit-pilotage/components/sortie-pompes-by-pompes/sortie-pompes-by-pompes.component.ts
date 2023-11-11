import {Component, ElementRef, Input, OnChanges, OnInit, SimpleChanges, ViewChild} from '@angular/core';
import {Chart, ChartConfiguration, ChartData, ChartType} from 'chart.js';
import {UtilsService} from "../../../../core/services/utils.service";
import {default as Annotation} from "chartjs-plugin-annotation";
import html2canvas from "html2canvas";
import {SortiePompeByPompe} from "../../views/pilotage/pilotage.component";

@Component({
  selector: 'easy-station-sortie-pompes-by-pompes',
  templateUrl: './sortie-pompes-by-pompes.component.html',
  styleUrls: ['./sortie-pompes-by-pompes.component.scss']
})
export class SortiePompesByPompesComponent implements OnChanges {

  @ViewChild("screen") screen!: ElementRef;
  @ViewChild("canvas") canvas!: ElementRef;
  @ViewChild("downloadLink") downloadLink!: ElementRef;

  @Input()
  sortiePompe!: SortiePompeByPompe[];
  loadingData: number[] = [];
  loadingLabesl: string[] = [];
  loading!: boolean;
  barChartData!:ChartData

  constructor(private utilsService: UtilsService) {
    Chart.register(Annotation)
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes.sortiePompe) {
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
    if(this.sortiePompe.length>0)
    {
      this.loadingData=[]
      this.loadingLabesl=[]
      this.sortiePompe.map(data=>{
        this.loadingLabesl.push(data.pompe)
        this.loadingData.push(data.total)
      })
    }
    this.updateBarChart()
  }
}
