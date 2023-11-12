import {Component, Input, OnInit} from '@angular/core';
import {CarburantService} from "../../services/carburant.service";
import {GestionFournisseurService} from "../../../inventaire/services/gestion-fournisseur.service";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {
  CarburantDTO,
  SaveCarburantRequest,
} from "../../../../core/models/gestion-carburant.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {NbWindowRef} from "@nebular/theme";
import {FournisseurDTO} from "../../../../core/models/inventoty.model";

@Component({
  selector: 'easy-station-crud-carburant',
  templateUrl: './crud-carburant.component.html',
  styleUrls: ['./crud-carburant.component.scss']
})
export class CrudCarburantComponent implements OnInit {

  @Input()
  carburant!: CarburantDTO;
  @Input()
  viewMode!: ViewMode;
  fournisseur$: Observable<AppDataState<FournisseurDTO[]>> | undefined
  public readonly VIEW_MODE=ViewMode
  carburantFormGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private service:CarburantService,private fournisseurService:GestionFournisseurService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<CrudCarburantComponent>) { }

  ngOnInit(): void {
    this.fournisseur$=this.fournisseurService.getAllFournisseur().pipe(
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
      this.carburantFormGroup = this.fb.group({
        nom: ["", Validators.required],
        cout: ["", [Validators.required,Validators.min(0)]],
        prix: ["", [Validators.required,Validators.min(0)]],
        ref: ["", Validators.required],
        //service: [false, Validators.required],
        typeCarburant: ["", Validators.required],
        remiseSntl: ["", Validators.required],
        codeSntl: ["", Validators.required],

      })
      this.carburantFormGroup.patchValue(this.carburant)
    }
    else if(this.viewMode==ViewMode.ADD){
      this.carburantFormGroup = this.fb.group({
        nom: ["", Validators.required],
        cout: [0, [Validators.required,Validators.min(0)]],
        prix: [0, [Validators.required,Validators.min(0)]],
        ref: ["", Validators.required],
        typeCarburant: ["", Validators.required],
        fournisseurId: ["", Validators.required],
        remiseSntl: ["", Validators.required],
        codeSntl: ["", Validators.required],

      })
    }
  }


  get c() {
    return this.carburantFormGroup.controls;
  }

  onSubmit() {
    this.submitted = true;
    // stop here if form is invalid
    if (!this.carburantFormGroup.valid) {
      this.onCarburantInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.carburantFormGroup.valid) {
      this.onUpdateCarburant();
    } else if (this.viewMode == ViewMode.ADD && this.carburantFormGroup.valid) {
      this.onAddCarburant();
    }
  }

  onCarburantInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAddCarburant() {
    let carburanr: SaveCarburantRequest = this.carburantFormGroup.value;
    this.service.saveCarburant(carburanr).subscribe({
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

  onUpdateCarburant() {
    let request:CarburantDTO=this.carburantFormGroup.value
    request.idProduit=this.carburant.idProduit
    this.service.updateCarburant(this.carburantFormGroup.value).subscribe({
      next: () => {
        this.utilsService.displaySucess('Produit modifié avec succes', 'Success');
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
