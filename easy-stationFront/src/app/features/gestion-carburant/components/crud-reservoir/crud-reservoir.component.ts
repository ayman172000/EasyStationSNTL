import {Component, Input, OnInit} from '@angular/core';
import {
  CarburantDTO,
  ReservoirDTO,
  SaveReservoirRequest, UpdateReservoirRequest
} from "../../../../core/models/gestion-carburant.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {ReservoirService} from "../../services/reservoir.service";
import {CarburantService} from "../../services/carburant.service";

@Component({
  selector: 'easy-station-crud-reservoir',
  templateUrl: './crud-reservoir.component.html',
  styleUrls: ['./crud-reservoir.component.scss']
})
export class CrudReservoirComponent implements OnInit {

  @Input()
  reservoir!: ReservoirDTO;
  @Input()
  viewMode!: ViewMode;

  carburant$: Observable<AppDataState<CarburantDTO[]>> | undefined
  public readonly VIEW_MODE=ViewMode
  reservoirFormGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private fb: FormBuilder,
              private utilsService: UtilsService,
              protected dialogRef: NbWindowRef<CrudReservoirComponent>,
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
    this.initPompeFormGroup();
  }

  initPompeFormGroup() {
    if(this.viewMode==ViewMode.UPDATE)
    {
      this.reservoirFormGroup = this.fb.group({
        nom: ["", Validators.required],
        capacite: ["", [Validators.required,Validators.min(0)]],
      })
      this.reservoirFormGroup.patchValue(this.reservoir)
    }
    else if(this.viewMode==ViewMode.ADD){
      this.reservoirFormGroup = this.fb.group({
        nom: ["", Validators.required],
        capacite: [0, [Validators.required,Validators.min(0)]],
        carburantId: ["", Validators.required],
      })
    }
  }


  get c() {
    return this.reservoirFormGroup.controls;
  }

  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.reservoirFormGroup.valid) {
      this.onFormInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.reservoirFormGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.reservoirFormGroup.valid) {
      this.onAdd();
    }
  }

  onFormInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let reservoir: SaveReservoirRequest = this.reservoirFormGroup.value;
    this.reservoirService.saveResrvoir(reservoir).subscribe({
      next: () => {
        this.utilsService.displaySucess('Reservoir ajoutée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  onUpdate() {
    let request: UpdateReservoirRequest = this.reservoirFormGroup.value
    request.reservoirId=this.reservoir.reservoirId
    this.reservoirService.updateReservoir(request).subscribe({
      next: () => {
        this.utilsService.displaySucess('Reservoir modifiée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
    /*this.reservoirService.updatePompe({pompeId:this.pompe.pompeId,
      nom:this.pompeFormGroup.controls['nom'].value,
      reservoir:this.pompe.reservoir,
      melange:this.pompeFormGroup.controls['melange'].value,
      indiceMecanique:this.pompeFormGroup.controls['indiceMecanique'].value,
      indiceElectronique:this.pompeFormGroup.controls['indiceMecanique'].value}).subscribe({
      next: () => {
        this.utilsService.displaySucess('Pompe modifiée avec succes', 'Success');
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
