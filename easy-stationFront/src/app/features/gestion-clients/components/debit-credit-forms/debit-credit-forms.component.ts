import {Component, Input, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, Validators} from '@angular/forms';
import {DebitCreditRequest} from "../../../../core/models/gestion-clients.model";
import {EmployeeDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../../HR/service/gestion-employe.service";
import {GestionClientsService} from "../../services/gestion-clients.service";
import {UtilsService} from "../../../../core/services/utils.service";

@Component({
  selector: 'easy-station-debit-credit-forms',
  templateUrl: './debit-credit-forms.component.html',
  styleUrls: ['./debit-credit-forms.component.scss']
})
export class DebitCreditFormsComponent implements OnInit {

  @Input()
  clientId!:number
  @Input()
  employeeId!:number
  debitCreditForm!: FormGroup;
  submitted = false;

  employe!:EmployeeDTO[]
  constructor(private formBuilder: FormBuilder,private hrService:GestionEmployeService,
              private clientService:GestionClientsService,private utilsService:UtilsService) {}

  ngOnInit(): void {
    this.initForm();
    this.hrService.getAllEmployee().subscribe(data=>{
      this.employe=data
    },error => {

    })
  }

  get c() {
    return this.debitCreditForm.controls;
  }

  initForm(): void {
    this.debitCreditForm = this.formBuilder.group({
      employeId: ["", Validators.required],
      montant: ["", [Validators.required, Validators.min(0)]],
      description: ["", Validators.required],
      fromWhat: ["", Validators.required],
      typePaiement: ["", Validators.required],
      typeOperation: ["", Validators.required]
    });
  }

  onSubmit(): void {
    if (this.debitCreditForm.valid) {
      const request: DebitCreditRequest = this.debitCreditForm.value;
      request.compteId=this.clientId
      if(request.typeOperation==='DEBIT')
      {
        this.clientService.debit(request).subscribe({
          next: () => {
            this.utilsService.displaySucess('operation enregistrér avec succes', 'Success');
            location.reload()
          },
          error: () => {
            this.utilsService.displayError('Une erreur est survenu', 'Erreur');
          }
        });
      }
      else if(request.typeOperation==='CREDIT')
      {
        this.clientService.credit(request).subscribe({
          next: () => {
            this.utilsService.displaySucess('operation enregistrér avec succes', 'Success');
            location.reload()
          },
          error: () => {
            this.utilsService.displayError('Une erreur est survenu', 'Erreur');
          }
        });
      }
    }
  }

}
