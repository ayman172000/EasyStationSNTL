import {Component, Input, OnInit} from '@angular/core';
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {OperateurDTO} from "../../../../core/models/hr.modele";
import {Client, CustomerAccount, Voiture} from "../../../../core/models/gestion-clients.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {ServiceAutoService} from "../../services/service-auto.service";
import {GestionFournisseurService} from "../../../inventaire/services/gestion-fournisseur.service";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {
  OperationService,
  OperationServiceRequest,
  ReglerOperationRequest
} from "../../../../core/models/service-auto.model";

@Component({
  selector: 'easy-station-regler-operation-dialog',
  templateUrl: './regler-operation-dialog.component.html',
  styleUrls: ['./regler-operation-dialog.component.scss']
})
export class ReglerOperationDialogComponent implements OnInit {

  @Input()
  operation!: OperationService;
  @Input()
  viewMode!: ViewMode;
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  account$: Observable<AppDataState<CustomerAccount[]>> | undefined;
  constructor(private service:ServiceAutoService,
              private clientService:GestionClientsService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<ReglerOperationDialogComponent>) { }

  ngOnInit(): void {
    this.account$=this.clientService.getAccountByClient(this.operation.client.clientId).pipe(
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
    this.initFormGroup();
  }

  initFormGroup() {
    this.formGroup = this.fb.group({
      typePaiement: ["", Validators.required],
      compteId: ["", Validators.required],
    })
  }


  get c() {
    return this.formGroup.controls;
  }

  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onInvalid();
    }
    else{
      this.onAdd();
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: ReglerOperationRequest={typePaiement:this.formGroup.controls['typePaiement'].value,
    compteId:this.formGroup.controls['compteId'].value}
    this.service.reglerOperation(request,this.operation.operationServiceId).subscribe({
      next: () => {
        this.utilsService.displaySucess('operation reglée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
    /*this.service.saveCarburant(carburanr).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit ajouté avec succes', 'Success');
        this.dismiss();
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });*/
  }

  onUpdate() {
    /*this.service.updateCarburant(this.carburantFormGroup.value).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit modifié avec succes', 'Success');
        this.dismiss();
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });*/
  }



  dismiss() {
    this.dialogRef.close();
  }

}
