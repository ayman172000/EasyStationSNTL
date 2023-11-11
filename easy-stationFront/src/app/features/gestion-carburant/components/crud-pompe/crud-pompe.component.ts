import {Component, Input, OnInit} from '@angular/core';
import {catchError, first, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {PompeDTO, ReservoirDTO, SavePompeRequest} from "../../../../core/models/gestion-carburant.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {PompeService} from "../../services/pompe.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {ReservoirService} from "../../services/reservoir.service";

@Component({
  selector: 'easy-station-crud-pompe',
  templateUrl: './crud-pompe.component.html',
  styleUrls: ['./crud-pompe.component.scss']
})
export class CrudPompeComponent implements OnInit {


  @Input()
  pompe!: PompeDTO;
  @Input()
  viewMode!: ViewMode;

  data$: Observable<AppDataState<PompeDTO>> | undefined;
  public readonly VIEW_MODE=ViewMode
  pompeFormGroup!: FormGroup;
  submitted = false;
  reservoir$!: Observable<AppDataState<ReservoirDTO[]>>
  readonly DataStateEnum = DataStateEnum;
  constructor(private pompeService: PompeService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<CrudPompeComponent>,
              private reservoirService:ReservoirService) {
  }

  ngOnInit(): void {
    this.reservoir$=this.reservoirService.getAllReservoirs().pipe(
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

    if (this.viewMode==ViewMode.UPDATE) {
      this.pompeFormGroup = this.fb.group({
        nom: ["", Validators.required],
        indiceMecanique: ["", [Validators.required,Validators.min(0)]],
        melange: ["", Validators.required],
      })
      this.pompeService.getPompe(this.pompe.pompeId)
        .pipe(first()).subscribe(c => {
        c.nom = c.nom;
        this.pompeFormGroup.patchValue(c);
      });
    }
    else
    {
      this.pompeFormGroup = this.fb.group({
        nom: ["", Validators.required],
        indiceMecanique: [0, [Validators.required,Validators.min(0)]],
        melange: [false, Validators.required],
        reservoirId: ["", Validators.required],
      })
    }
  }






  get c() {
    return this.pompeFormGroup.controls;
  }



  onSubmit() {
    this.submitted = true;

    // stop here if form is invalid
    if (!this.pompeFormGroup.valid) {
      this.onPompeInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.pompeFormGroup.valid) {
      this.onUpdatePompe();
    } else if (this.viewMode == ViewMode.ADD && this.pompeFormGroup.valid) {
      this.onAddPompe();
    }
  }

  onPompeInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAddPompe() {
    let pompe: SavePompeRequest = this.pompeFormGroup.value;
    this.pompeService.savePompe(pompe).subscribe({
      next: () => {
        this.utilsService.displaySucess('Pompe ajoutée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  onUpdatePompe() {
      this.pompeService.updatePompe({pompeId:this.pompe.pompeId,
        nom:this.pompeFormGroup.controls['nom'].value,
        reservoir:this.pompe.reservoir,
        melange:this.pompeFormGroup.controls['melange'].value,
        indiceMecanique:this.pompeFormGroup.controls['indiceMecanique'].value,
        indiceElectronique:this.pompeFormGroup.controls['indiceMecanique'].value}).subscribe({
        next: () => {
          this.utilsService.displaySucess('Pompe modifiée avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
    });
  }



  dismiss() {
    this.dialogRef.close();
  }

}
