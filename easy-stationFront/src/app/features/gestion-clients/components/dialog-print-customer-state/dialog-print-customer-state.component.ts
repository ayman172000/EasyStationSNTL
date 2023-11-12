import {Component, Input, OnInit} from '@angular/core';
import {NbCalendarRange, NbDateService} from "@nebular/theme";
import {HttpClient, HttpParams} from "@angular/common/http";

@Component({
  selector: 'easy-station-dialog-print-customer-state',
  templateUrl: './dialog-print-customer-state.component.html',
  styleUrls: ['./dialog-print-customer-state.component.scss']
})
export class DialogPrintCustomerStateComponent implements OnInit {

  range: NbCalendarRange<Date>;
  @Input()
  clientId!: number
  @Input()
  fournisseurId!:number

  constructor(protected dateService: NbDateService<Date>, private _http: HttpClient) {
    this.range = {
      start: this.dateService.addDay(this.monthStart, 3),
      end: this.dateService.addDay(this.monthEnd, -3),
    };
  }

  get monthStart(): Date {
    return this.dateService.getMonthStart(new Date());
  }

  get monthEnd(): Date {
    return this.dateService.getMonthEnd(new Date());
  }

  ngOnInit(): void {
  }


  print() {
    if (this.range.start && this.range.end) {
      if(this.fournisseurId)
      {
        let req:GenerateSituationAccountReq={from:this.range.start,to:this.range.end,compteId:this.fournisseurId}
        this._http.post<ArrayBuffer>("http://localhost:9090/generate/Situation-compte-fournisseur",req,{
          responseType: 'arraybuffer' as 'json'
        }).subscribe({
          next: (data: ArrayBuffer) => {
            const blob = new Blob([data], {type: 'application/pdf'});
            const pdfUrl = URL.createObjectURL(blob);
            window.open(pdfUrl, '_blank');
          },
          error: (error) => {
            console.error('Erreur lors de la génération de la facture :', error);
          }
        })
      }
      if(this.clientId)
      {
        let req:GenerateSituationAccountReq={from:this.range.start,to:this.range.end,compteId:this.clientId}
        this._http.post<ArrayBuffer>("http://localhost:9090/generate/Situation-compte",req,{
          responseType: 'arraybuffer' as 'json'
        }).subscribe({
          next: (data: ArrayBuffer) => {
            const blob = new Blob([data], {type: 'application/pdf'});
            const pdfUrl = URL.createObjectURL(blob);
            window.open(pdfUrl, '_blank');
          },
          error: (error) => {
            console.error('Erreur lors de la génération de la facture :', error);
          }
        })
      }
    }
  }
}

export interface GenerateSituationAccountReq {
  compteId: number
  from: Date
  to: Date
}
