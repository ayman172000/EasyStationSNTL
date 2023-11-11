import {Component, Input, OnInit} from '@angular/core';
import {Client, SaveVoitureRequest, Voiture} from "../../../../core/models/gestion-clients.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState, DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {GestionParcAutoService} from "../../services/gestion-parc-auto.service";
import {GestionClientsService} from "../../services/gestion-clients.service";

@Component({
  selector: 'easy-station-crud-parc-auto',
  templateUrl: './crud-parc-auto.component.html',
  styleUrls: ['./crud-parc-auto.component.scss']
})
export class CrudParcAutoComponent implements OnInit {

  @Input()
  voiture!: Voiture;
  @Input()
  viewMode!: ViewMode;

  data$: Observable<AppDataState<Voiture>> | undefined;
  public readonly VIEW_MODE = ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  clients$!: Observable<AppDataState<Client[]>>

  constructor(private service: GestionParcAutoService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<CrudParcAutoComponent>,
              private clientService: GestionClientsService) {
  }

  ngOnInit(): void {
    this.initFormGroup();
    this.clients$ = this.clientService.getListClient().pipe(
      map(response => {
        return ({dataState: DataStateEnum.LOADED, data: response})
      }),
      startWith({dataState: DataStateEnum.LOADING}),
      catchError(err => of({
        dataState: DataStateEnum.ERROR,
        errorMessage: err.message,
        this: this.utilsService.displayError('Une erreur technique est survenue', "Erreur")
      }))
    );

  }

  initFormGroup() {

    if (this.viewMode == ViewMode.UPDATE) {
      this.formGroup = this.fb.group({
        matricule: [null, Validators.required],
        numeroChassis: ['', Validators.required],
        model: ['', Validators.required],
        marque: ['', Validators.required],
        contourKilometrage: ['', Validators.required],
        categorieVoiture: ['', Validators.required],
        carburant: ['', Validators.required],
        nombreCylindre: ['', Validators.required],
        puissanceFiscale: ['', [Validators.required]],
        hybride: ['', Validators.required],
        clientId: ['', Validators.required],
      })
      this.formGroup.patchValue(this.voiture)
    } else {
      this.formGroup = this.fb.group({
          matricule: [null, Validators.required],
          numeroChassis: ['', Validators.required],
          model: ['', Validators.required],
          marque: ['', Validators.required],
          contourKilometrage: ['', Validators.required],
          categorieVoiture: ['', Validators.required],
          carburant: ['', Validators.required],
          nombreCylindre: ['', Validators.required],
          puissanceFiscale: ['', [Validators.required]],
          hybride: ['', Validators.required],
          clientId: ['', Validators.required],
        }
      )
    }
  }


  get c() {
    return this.formGroup.controls;
  }


  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onInvalid();
    } else if (this.viewMode == ViewMode.UPDATE && this.formGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let voitureReq: SaveVoitureRequest = this.formGroup.value;
    this.service.saveVoiture(voitureReq).subscribe({
      next: () => {
        this.utilsService.displaySucess('Voiture ajoutée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  onUpdate() {
    let req: SaveVoitureRequest = this.formGroup.value
    this.service.updateVoitute(req,this.voiture.voitureId).subscribe({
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
