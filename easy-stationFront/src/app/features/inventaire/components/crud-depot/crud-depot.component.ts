import {Component, Input, OnInit} from '@angular/core';
import {ViewMode} from "../../../../core/models/viewMode.model";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {Depot} from "../../../../core/models/inventaire.model";
import {DataStateEnum} from "../../../../core/state/state";
import {StockDepotService} from "../../services/stock-depot.service";

@Component({
  selector: 'easy-station-crud-depot',
  templateUrl: './crud-depot.component.html',
  styleUrls: ['./crud-depot.component.scss']
})
export class CrudDepotComponent implements OnInit {

  @Input()
  depot!: Depot;
  @Input()
  viewMode!: ViewMode;

  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private service: StockDepotService, private fb: FormBuilder,
              private utilsService: UtilsService, protected dialogRef: NbWindowRef<CrudDepotComponent>,) {
  }

  ngOnInit(): void {
    this.initFormGroup();
  }

  initFormGroup() {
    this.formGroup = this.fb.group({
      adresse: ["", Validators.required],
    })
    if (this.viewMode==ViewMode.UPDATE) {
      this.formGroup.patchValue(this.depot);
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
    let req:Depot={depotId:0,address:this.formGroup.controls['adresse'].value}
    this.service.saveDepot(req).subscribe({
        next: () => {
          this.utilsService.displaySucess('Depot modifié avec succes', 'Success');
          this.dismiss();
          location.reload()
        },
        error: () => {
          this.utilsService.displayError('Une erreur est survenu', 'Erreur');
        }
      })
  }

  onUpdate() {
    this.depot.address=this.formGroup.controls['adresse'].value
    this.service.updateDepot(this.depot).subscribe({
      next: () => {
        this.utilsService.displaySucess('Depot modifié avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    })
  }



  dismiss() {
    this.dialogRef.close();
  }

}
