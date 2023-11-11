import { Component, OnInit } from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {
  CarburantDTO,
  ChangementDesPrixCarburant,
} from "../../../../core/models/gestion-carburant.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {ReservoirService} from "../../services/reservoir.service";
import {CarburantService} from "../../services/carburant.service";

@Component({
  selector: 'easy-station-dialog-changement-des-prix',
  templateUrl: './dialog-changement-des-prix.component.html',
  styleUrls: ['./dialog-changement-des-prix.component.scss']
})
export class DialogChangementDesPrixComponent implements OnInit {

  carburant$: Observable<AppDataState<CarburantDTO[]>> | undefined
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private fb: FormBuilder,
              private utilsService: UtilsService,
              protected dialogRef: NbWindowRef<DialogChangementDesPrixComponent>,
              private reservoirService:ReservoirService,
              private carburantService:CarburantService) {
  }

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

      this.formGroup = this.fb.group({
        carburantId: ["", Validators.required],
        price: ["", [Validators.required,Validators.min(0)]],
      })
  }


  get c() {
    return this.formGroup.controls;
  }

  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onFormInvalid();
    } else if (this.formGroup.valid) {
      this.onAdd();
    }
  }

  onFormInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: ChangementDesPrixCarburant = this.formGroup.value;
    this.carburantService.changementPrix(request).subscribe({
        next: () => {
          this.utilsService.displaySucess('Reservoir ajoutée avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      });
    // this.reservoirService.saveResrvoir(reservoir).subscribe({
    //   next: () => {
    //     this.utilsService.displaySucess('Reservoir ajoutée avec succes', 'Success');
    //     this.dismiss();
    //   },
    //   error: () => {
    //     this.utilsService.displayError('Une erreur est survenu', 'Erreur');
    //   }
    // });
  }
  dismiss() {
    this.dialogRef.close();
  }


}
