import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { GestionPompisteComponent } from './views/gestion-pompiste/gestion-pompiste.component';
import { GestionOperateurComponent } from './views/gestion-operateur/gestion-operateur.component';
import { CrudEmployeComponent } from './component/crud-employe/crud-employe.component';
import {SharedModule} from "../../_shared/shared/shared.module";
import { EmployeAccountComponent } from './component/employe-account/employe-account.component';
import {Ng2SmartTableModule} from "ng2-smart-table";
import {GestionClientModule} from "../gestion-clients/gestion-client.module";
import { DebitCreditEmployeeComponent } from './component/debit-credit-employee/debit-credit-employee.component';



@NgModule({
  declarations: [
    GestionPompisteComponent,
    GestionOperateurComponent,
    CrudEmployeComponent,
    EmployeAccountComponent,
    DebitCreditEmployeeComponent
  ],
  imports: [
    CommonModule,
    SharedModule,
    Ng2SmartTableModule,
    GestionClientModule
  ]
})
export class HrModule { }
