import {Component, Input, OnInit} from '@angular/core';
import {ViewMode} from "../../../../core/models/viewMode.model";
import {DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {ReservoirService} from "../../../gestion-carburant/services/reservoir.service";
import {GestionFournisseurService} from "../../services/gestion-fournisseur.service";
import {FournisseurDTO} from "../../../../core/models/inventoty.model";

@Component({
  selector: 'easy-station-crud-fournisseur',
  templateUrl: './crud-fournisseur.component.html',
  styleUrls: ['./crud-fournisseur.component.scss']
})
export class CrudFournisseurComponent implements OnInit {

  @Input()
  fournisseur!: FournisseurDTO;
  @Input()
  viewMode!: ViewMode;

  public readonly VIEW_MODE=ViewMode
  fournisseurFormGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private fournisseurService: GestionFournisseurService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<CrudFournisseurComponent>,
              private reservoirService:ReservoirService) {
  }

  ngOnInit(): void {
    this.initFournisseurFormGroup();
  }

  initFournisseurFormGroup() {
    this.fournisseurFormGroup = this.fb.group({
      fournisseurId: [""],
      nomComplet: ["", Validators.required],
      ice: ["", Validators.required],
      identifiantFiscal: ["", Validators.required],
      cnss: ["", Validators.required],
      patente: ["", Validators.required],
      tel: ["", Validators.required],
      mail: ["", Validators.required],
      rc: ["", Validators.required],
    })
    if (this.viewMode==ViewMode.UPDATE) {
        this.fournisseurFormGroup.patchValue(this.fournisseur);
    }
  }

  get c() {
    return this.fournisseurFormGroup.controls;
  }



  onSubmit() {
    this.submitted = true;

    // stop here if form is invalid
    if (!this.fournisseurFormGroup.valid) {
      this.onFourniseurInvalid();
    } else if ( this.viewMode == ViewMode.UPDATE &&this.fournisseurFormGroup.valid) {
      this.onUpdateFournisseur();
    } else if (this.viewMode == ViewMode.ADD && this.fournisseurFormGroup.valid) {
      this.onAddFournisseur();
    }
  }

  onFourniseurInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAddFournisseur() {
    let fournisseur: FournisseurDTO = this.fournisseurFormGroup.value;
    this.fournisseurService.saveFournisseur(fournisseur).subscribe({
      next: () => {
        this.utilsService.displaySucess('Fournisseur ajouté avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  onUpdateFournisseur() {
    this.fournisseurService.updateFournisseur(this.fournisseurFormGroup.value).subscribe({
      next: () => {
        this.utilsService.displaySucess('Fournisseur modifié avec succes', 'Success');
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
