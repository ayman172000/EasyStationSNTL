import {Component, Input, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {EmployeeDTO} from "../../../../core/models/hr.modele";
import {GestionEmployeService} from "../../service/gestion-employe.service";
import {GestionClientsService} from "../../../gestion-clients/services/gestion-clients.service";
import {UtilsService} from "../../../../core/services/utils.service";
import {DebitCreditRequest} from "../../../../core/models/gestion-clients.model";

@Component({
  selector: 'easy-station-debit-credit-employee',
  templateUrl: './debit-credit-employee.component.html',
  styleUrls: ['./debit-credit-employee.component.scss']
})
export class DebitCreditEmployeeComponent implements OnInit {
  @Input()
  employeeId!:number
  debitCreditForm!: FormGroup;

  employe!:EmployeeDTO[]
  constructor(private formBuilder: FormBuilder,private hrService:GestionEmployeService,
              private utilsService:UtilsService) {}

  ngOnInit(): void {
    this.initForm();
    this.hrService.getAllEmployee().subscribe(data=>{
      this.employe=data
    },error => {

    })
  }

  initForm(): void {
    this.debitCreditForm = this.formBuilder.group({
      montant: ["", [Validators.required, Validators.min(0)]],
      description: ["", Validators.required],
      typeOperation: ["", Validators.required]
    });
  }

  onSubmit(): void {
    if (this.debitCreditForm.valid) {
      const request: DebitCreditRequest = this.debitCreditForm.value;
      console.log(request)
      request.employeId=this.employeeId
      if(request.typeOperation==='DEBIT')
      {
        this.hrService.debit({montant:request.montant,description:request.description,compteId:this.employeeId}).subscribe({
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
        this.hrService.credit({montant:request.montant,description:request.description,compteId:this.employeeId}).subscribe({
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
