import {Component, Input, OnInit} from '@angular/core';
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {Client} from "../../../../core/models/gestion-clients.model";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {FacturesDevisService} from "../../services/factures-devis.service";
import {Devis} from "../../../../core/models/ventes";

@Component({
  selector: 'easy-station-dialog-devis',
  templateUrl: './dialog-devis.component.html',
  styleUrls: ['./dialog-devis.component.scss']
})
export class DialogDevisComponent implements OnInit {

  @Input()
  devis!: Devis;
  @Input()
  viewMode!: ViewMode;
  client$: Observable<AppDataState<Client[]>> | undefined
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private service:FacturesDevisService,private clientService:GestionClientsService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<DialogDevisComponent>) { }

  ngOnInit(): void {
    this.client$=this.clientService.getListClient().pipe(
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
    if(this.viewMode==ViewMode.UPDATE)
    {
      this.formGroup = this.fb.group({
        clientId: ["", Validators.required],
      })
      this.formGroup.patchValue(this.devis)
    }
    else if(this.viewMode==ViewMode.ADD){
      this.formGroup = this.fb.group({
        clientId: ["", Validators.required],
      })
    }
  }


  get c() {
    return this.formGroup.controls;
  }

  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onFormInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.formGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onFormInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let clientId = this.formGroup.controls['clientId'].value;
    this.service.saveDevis(clientId).subscribe({
      next: () => {
        this.utilsService.displaySucess('Devis initié avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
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
