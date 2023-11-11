import {Component, Input, OnInit} from '@angular/core';
import {ViewMode} from "../../../../core/models/viewMode.model";
import {AppDataState,DataStateEnum} from "../../../../core/state/state";
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {UtilsService} from "../../../../core/services/utils.service";
import {NbWindowRef} from "@nebular/theme";
import {EmployeeDTO, OperateurDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../service/gestion-employe.service";

@Component({
  selector: 'easy-station-crud-employe',
  templateUrl: './crud-employe.component.html',
  styleUrls: ['./crud-employe.component.scss']
})
export class CrudEmployeComponent implements OnInit {

  @Input()
  employee!: EmployeeDTO;
  @Input()
  viewMode!: ViewMode;
  @Input()
  from!:string
  public readonly VIEW_MODE=ViewMode
  formGroup!: FormGroup;
  submitted = false;
  readonly DataStateEnum = DataStateEnum;
  constructor(private service:GestionEmployeService,
              private fb:FormBuilder,private utilsService:UtilsService,
              protected dialogRef: NbWindowRef<CrudEmployeComponent>) { }

  ngOnInit(): void {
    this.initFormGroup();
  }

  initFormGroup() {
    this.formGroup = this.fb.group({
      nom: ["", Validators.required],
      prenom: ["", Validators.required],
      salary: ["", [Validators.required,Validators.min(0)]],

    })
    if(this.viewMode==ViewMode.UPDATE)
    {
      this.formGroup.patchValue(this.employee)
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
    } else if ( this.viewMode == ViewMode.UPDATE &&this.formGroup.valid) {
      if(this.from=="pompiste")
      {
        this.onUpdatePompiste()
      }
      else
      {
        this.onUpdateOperateur()
      }
    } else if (this.viewMode == ViewMode.ADD && this.formGroup.valid) {
      if(this.from=="pompiste")
      {
        this.onAddPompiste();
      }
      else
      {
        this.onAddOperateur();
      }
    }
  }

  onInvalid() {
    this.utilsService.displayError('Formulaire invalid', 'Erreur');
  }

  onAddPompiste() {
    let employee: EmployeeDTO = this.formGroup.value;
    this.service.savePompiste(employee).subscribe({
      next: () => {
        this.utilsService.displaySucess('Pompiste ajouté avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  onUpdatePompiste() {
    let req:EmployeeDTO=this.formGroup.value
    req.id=this.employee.id
    this.service.updatePompiste(req).subscribe({
      next: () => {
        this.utilsService.displaySucess('Pompiste modifié avec succes', 'Success');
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

  private onUpdateOperateur() {
    let req:EmployeeDTO=this.formGroup.value
    req.id=this.employee.id
    this.service.updateOperateur(req).subscribe({
      next: () => {
        this.utilsService.displaySucess('Operateur modifié avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }

  private onAddOperateur() {
    let employee: EmployeeDTO = this.formGroup.value;
    this.service.saveOperateur(employee).subscribe({
      next: () => {
        this.utilsService.displaySucess('Operateur ajouté avec succes', 'Success');
        this.dismiss();
        location.reload()
      },
      error: () => {
        this.utilsService.displayError('Une erreur est survenu', 'Erreur');
      }
    });
  }
}
