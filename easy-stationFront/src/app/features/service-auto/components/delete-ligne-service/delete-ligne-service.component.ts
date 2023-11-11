import {Component, Input, OnInit} from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {Depot} from "../../../../core/models/inventaire.model";
import {StockDepotService} from "../../../inventaire/services/stock-depot.service";
import {ServiceAutoService} from "../../services/service-auto.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {NbWindowRef} from "@nebular/theme";

@Component({
  selector: 'easy-station-delete-ligne-service',
  templateUrl: './delete-ligne-service.component.html',
  styleUrls: ['./delete-ligne-service.component.scss']
})
export class DeleteLigneServiceComponent implements OnInit {

  @Input()
  productId!:number
  @Input()
  qte!:number
  @Input()
  lingeOperationid!:number
  depot$:Observable<AppDataState<Depot[]>> | undefined
  form!:FormGroup
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private stockService:StockDepotService,
              private service:ServiceAutoService,
              private utilsService:UtilsService,
              private formBuilder:FormBuilder,
              protected dialogRef: NbWindowRef<DeleteLigneServiceComponent>) { }

  ngOnInit(): void {
    this.depot$=this.stockService.getAllDepot().pipe(
      map(function (response) {
        return ({dataState: DataStateEnum.LOADED, data: response})
      }),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError(err => of({
        dataState: DataStateEnum.ERROR,
        errorMessage: err.error.message,
        this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      }))
    );
    this.initFormGroup()
  }

  initFormGroup()
  {
   this.form=this.formBuilder.group({
     depotId:['',Validators.required]
   })
  }

  get c() {
    return this.form.controls;
  }

  delete()
  {
    this.submitted=true
    if(this.form.invalid)
    {
      this.utilsService.displayError('Invalid Forms','Error')
      return;
    }
    this.service.deleteLigneOperationService(this.form.controls['depotId'].value,this.productId,this.qte,this.lingeOperationid).subscribe({
      next:()=>{
        this.utilsService.displaySucess('Ligne supprimée avec succes','Succes')
        this.dismiss()
        location.reload()
      }
      , error:(err)=>{
        this.utilsService.displayError('Une erreur technique est survenue', "Erreur")      }
    })
  }

  dismiss() {
    this.dialogRef.close();
  }


}
