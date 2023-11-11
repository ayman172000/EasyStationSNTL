import {Component, ElementRef, Input, OnChanges, OnInit, SimpleChanges, ViewChild} from '@angular/core';
import {Chart, ChartConfiguration, ChartData, ChartType} from 'chart.js';
import {UtilsService} from "../../../../core/services/utils.service";
import {default as Annotation} from "chartjs-plugin-annotation";
import html2canvas from "html2canvas";
import {CommandeByTypeCount} from "../../views/pilotage/pilotage.component";

@Component({
  selector: 'easy-station-commande-by-type',
  templateUrl: './commande-by-type.component.html',
  styleUrls: ['./commande-by-type.component.scss']
})
export class CommandeByTypeComponent implements OnChanges {
  @ViewChild("screen") screen!: ElementRef;
  @ViewChild("canvas") canvas!: ElementRef;
  @ViewChild("downloadLink") downloadLink!: ElementRef;

  @Input()
  commande!: CommandeByTypeCount[];

  loadingData: number[] = [];
  loadingLabesl: string[] = [];
  loading!: boolean;
  pieChartData!:ChartData

  constructor(private utilsService: UtilsService) {
    Chart.register(Annotation)
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes.commande) {
      this.onSubmit();
    }
  }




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
      labels: this.loadingLabesl,
      datasets: [
        {
          data:this.loadingData,
          backgroundColor: ["#E35B3F","#771A57","#DC3554"],
          hoverBackgroundColor: ["#E35B3F","#771A57","#DC3554"],
          borderColor: ["#E35B3F","#771A57","#DC3554"],
        }
      ]
    }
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

    if (this.commande.length !== 0) {
      this.loadingLabesl = []
      this.loadingData = []
      this.commande.map(data => {
        //if (!this.loadingData.includes(data.total) && !this.loadingLabesl.includes(data.nom)) {
        this.loadingData.push(data.count)
        this.loadingLabesl.push(data.type)
        //}
      })
    }
    this.updatePieChart();
  }
}
