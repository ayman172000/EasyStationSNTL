import {Component, Input, OnInit} from '@angular/core';
import {CarburantDTO} from "../../../../core/models/gestion-carburant.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {GestionFournisseurService} from "../../../inventaire/services/gestion-fournisseur.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {OperateurDTO} from "../../../../core/models/hr.modele";
import {Client, Voiture} from "../../../../core/models/gestion-clients.model";
import {ServiceAutoService} from "../../services/service-auto.service";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {OperationServiceRequest} from "../../../../core/models/service-auto.model";
import {GestionEmployeService} from "../../../HR/service/gestion-employe.service";
import {GestionParcAutoService} from "../../../gestion-clients/services/gestion-parc-auto.service";

@Component({
  selector: 'easy-station-crud-operations-services',
  templateUrl: './crud-operations-services.component.html',
  styleUrls: ['./crud-operations-services.component.scss']
})
export class CrudOperationsServicesComponent implements OnInit {

  @Input()
  carburant!: CarburantDTO;
  @Input()
  viewMode!: ViewMode;
  operateur$: Observable<AppDataState<OperateurDTO[]>> | undefined
  clients$: Observable<AppDataState<Client[]>> | undefined
  voitures$: Voiture[] | undefined
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private service:ServiceAutoService,
              private voitureService:GestionParcAutoService,
              private clientService:GestionClientsService,
              private employeService:GestionEmployeService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<CrudOperationsServicesComponent>) { }

  ngOnInit(): void {
    this.operateur$=this.employeService.getAllOperateur().pipe(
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
    this.clients$=this.clientService.getListClient().pipe(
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
        operateurId: ["", Validators.required],
        clientId: ["", Validators.required],
        voitureId: ["", Validators.required],

      })
      this.formGroup.patchValue(this.carburant)
  }


  get c() {
    return this.formGroup.controls;
  }

  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.formGroup.valid) {
      this.onUpdate();
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      this.onAdd();
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: OperationServiceRequest = this.formGroup.value;
    this.service.saveOperationService(request).subscribe({
      next: () => {
        this.utilsService.displaySucess('Operation ajouté avec succes', 'Success');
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

  onSelectClient($event: any) {
    this.voitureService.allVoitureByClient($event).subscribe({
      next: (data) => {
        this.voitures$=data
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    })
    }
}
