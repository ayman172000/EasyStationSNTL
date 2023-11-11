import {Component, Input, OnInit} from '@angular/core';
import {SortiePompe} from "../../../../core/models/ventes";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";

import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {PompeDTO} from "../../../../core/models/gestion-carburant.model";
import {PompisteDTO} from "../../../../core/models/hr.modele";
import {PompeService} from "../../../gestion-carburant/services/pompe.service";
import {GestionEmployeService} from "../../../HR/service/gestion-employe.service";
import {SortiePompesService} from "../../services/sortie-pompes.service";

@Component({
  selector: 'easy-station-dialog-sortie-pompe',
  templateUrl: './dialog-sortie-pompe.component.html',
  styleUrls: ['./dialog-sortie-pompe.component.scss']
})
export class DialogSortiePompeComponent implements OnInit {

  @Input()
  sortiePompe!: SortiePompe;
  @Input()
  viewMode!: ViewMode;
  pompe: Observable<AppDataState<PompeDTO[]>> | undefined
  pompiste: Observable<AppDataState<PompisteDTO[]>> | undefined
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private service:SortiePompesService,private pompeService:PompeService,private pompisteService:GestionEmployeService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<DialogSortiePompeComponent>) { }

  ngOnInit(): void {
    this.pompiste=this.pompisteService.getAllPompiste().pipe(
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
    this.pompe=this.pompeService.getAllPompewithoutPagination().pipe(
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
        pompeId: ["", Validators.required],
        pompisteId: ["", Validators.required],
        indice: ["", [Validators.required,Validators.min(0)]],
        indiceMeca: ["", [Validators.required,Validators.min(0)]],
      })
      this.formGroup.patchValue(this.sortiePompe)
    }
    else if(this.viewMode==ViewMode.ADD){
      this.formGroup = this.fb.group({
        pompeId: ["", Validators.required],
        pompisteId: ["", Validators.required],
        indice: ["", Validators.required],
        indiceMeca: ["", Validators.required],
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
    let request = this.formGroup.value;

      this.service.saveSortiePompe(request).subscribe({
        next: () => {
          this.utilsService.displaySucess('Pompe cloturée avec succes', 'Success');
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
