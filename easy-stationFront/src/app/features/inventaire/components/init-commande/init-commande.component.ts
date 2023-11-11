import { Component, OnInit } from '@angular/core';
import {catchError, map, Observable, of, startWith} from "rxjs";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {PompeDTO} from "../../../../core/models/gestion-carburant.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {Commande, FournisseurDTO, InitCommandeRequest} from "../../../../core/models/inventoty.model";
import {ProduitServiceService} from "../../services/produit-service.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {GestionFournisseurService} from "../../services/gestion-fournisseur.service";
import {saveProductRequest} from "../../../../core/models/inventaire.model";
import {CommandesService} from "../../services/commandes.service";

@Component({
  selector: 'easy-station-init-commande',
  templateUrl: './init-commande.component.html',
  styleUrls: ['./init-commande.component.scss']
})
export class InitCommandeComponent implements OnInit {

  data$: Observable<AppDataState<Commande>> | undefined;
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  fournisseur!: Observable<AppDataState<FournisseurDTO[]>>
  readonly DataStateEnum = DataStateEnum;
  typeProduct!: string;
  constructor(private service:CommandesService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<InitCommandeComponent>,
              private fournisseurService:GestionFournisseurService) {
  }

  ngOnInit(): void {
    this.fournisseur=this.fournisseurService.getAllFournisseur().pipe(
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
    this.formGroup=this.fb.group({
      fournisseurId: ["",Validators.required],
      typeCommande:["",Validators.required]
    })
  }






  get c() {
    return this.formGroup.controls;
  }



  onSubmit() {
    this.submitted = true;
    if (!this.formGroup.valid) {
      this.onInvalid();
    } else
    {
      this.onAdd();
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let request: InitCommandeRequest = this.formGroup.value;
    this.service.initCommande(request).subscribe({
      next: () => {
        this.utilsService.displaySucess('Commande initiée avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  dismiss() {
    this.dialogRef.close()
  }
}
