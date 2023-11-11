import {Component, Input, OnInit} from '@angular/core';
import {Commande, FournisseurDTO} from "../../../../core/models/inventoty.model";
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {GestionFournisseurService} from "../../services/gestion-fournisseur.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {DataStateEnum} from "../../../../core/state/state";
import {CommandesService} from "../../services/commandes.service";

@Component({
  selector: 'easy-station-operation-fournisseur-accounts',
  templateUrl: './operation-fournisseur-accounts.component.html',
  styleUrls: ['./operation-fournisseur-accounts.component.scss']
})
export class OperationFournisseurAccountsComponent implements OnInit {

  @Input()
  fournisseurId!: number;
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;

  constructor(private fournisseurService: GestionFournisseurService, private fb: FormBuilder,
              private utilsService: UtilsService) {
  }

  ngOnInit(): void {
    this.initFormGroup();
  }

  initFormGroup() {
    this.formGroup = this.fb.group({
      typeOpaeration: ["",Validators.required],
      typePaiement: ["", Validators.required],
      montant: ["", [Validators.required,Validators.min(0)]],
    })

  }

  get c() {
    return this.formGroup.controls;
  }


  onSubmit() {
    this.submitted = true;

    // stop here if form is invalid
    if (!this.formGroup.valid) {
      this.onFormsInvalid();
    } else{
      this.onAdd();
    }
  }

  onFormsInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAdd() {
    let req: OperationFournisseurRequest = this.formGroup.value;
    req.fournisseurId=this.fournisseurId
    req.type=this.formGroup.controls['typeOpaeration'].value
    this.fournisseurService.saveOperationFournisseur(req).subscribe({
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




  dismiss() {
    this.formGroup.reset()
  }

}

export interface OperationFournisseurRequest {
  type: string
  typePaiement: string
  fournisseurId: number
  montant: number
}
