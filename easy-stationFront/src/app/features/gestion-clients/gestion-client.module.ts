import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {SharedModule} from "../../_shared/shared/shared.module";
import { GestionClientsComponent } from './views/gestion-clients/gestion-clients.component';
import { CrudClientsComponent } from './components/crud-clients/crud-clients.component';
import {NbCalendarRangeModule, NbContextMenuModule} from "@nebular/theme";
import { GestionParcAutoComponent } from './views/gestion-parc-auto/gestion-parc-auto.component';
import { CrudParcAutoComponent } from './components/crud-parc-auto/crud-parc-auto.component';
import { ComptesClientsComponent } from './components/comptes-clients/comptes-clients.component';
import {Ng2SmartTableModule} from "ng2-smart-table";
import { DebitCreditFormsComponent } from './components/debit-credit-forms/debit-credit-forms.component';
import { DetailsVoitureComponent } from './components/details-voiture/details-voiture.component';
import { DialogPrintCustomerStateComponent } from './components/dialog-print-customer-state/dialog-print-customer-state.component';
import {InventaireModule} from "../inventaire/inventaire.module";



@NgModule({
    declarations: [
        GestionClientsComponent,
        CrudClientsComponent,
        GestionParcAutoComponent,
        CrudParcAutoComponent,
        ComptesClientsComponent,
        DebitCreditFormsComponent,
        DetailsVoitureComponent,
        DialogPrintCustomerStateComponent,
    ],
    exports: [
        DebitCreditFormsComponent
    ],
    imports: [
        CommonModule,
        SharedModule,
        NbContextMenuModule,
        Ng2SmartTableModule,
        NbCalendarRangeModule,
        InventaireModule
    ]
})
export class GestionClientModule { }
