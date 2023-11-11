import {Component, Input, OnInit} from '@angular/core';
import {CarburantDTO} from "../../../../core/models/gestion-carburant.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {CarburantService} from "../../../gestion-carburant/services/carburant.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {FacturesDevisService} from "../../services/factures-devis.service";
import {DetailsFactures, LigneFactureCarburantRequest} from "../../../../core/models/ventes";

@Component({
  selector: 'easy-station-dialog-details-factures',
  templateUrl: './dialog-details-factures.component.html',
  styleUrls: ['./dialog-details-factures.component.scss']
})
export class DialogDetailsFacturesComponent implements OnInit {

  @Input()
  detailsFacture!: DetailsFactures;
  @Input()
  viewMode!: ViewMode;
  @Input()
  factureId!:number
  carburant$: Observable<AppDataState<CarburantDTO[]>> | undefined
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private carburantService:CarburantService,private service:FacturesDevisService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<DialogDetailsFacturesComponent>) { }

  ngOnInit(): void {
    this.carburant$=this.carburantService.getAllCarburant().pipe(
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
        carburantId: ["", Validators.required],
        qte:["", [Validators.required,Validators.min(0)]],
        remise: ["", [Validators.required,Validators.min(0)]],
      })
      this.formGroup.patchValue(this.detailsFacture)
    }
    else if(this.viewMode==ViewMode.ADD){
      this.formGroup = this.fb.group({
        carburantId: ["", Validators.required],
        qte:["", [Validators.required,Validators.min(0)]],
        remise: ["", [Validators.required,Validators.min(0)]],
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
      this.onFormsInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.formGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onFormsInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: LigneFactureCarburantRequest = this.formGroup.value;
    request.factureId=this.factureId
    this.service.addLigneFactureCarburant(request).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit ajouté avec succes', 'Success');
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
