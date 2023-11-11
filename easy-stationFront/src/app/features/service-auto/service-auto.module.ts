import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { OperationsServicesComponent } from './views/operations-services/operations-services.component';
import {SharedModule} from "../../_shared/shared/shared.module";
import { CrudOperationsServicesComponent } from './components/crud-operations-services/crud-operations-services.component';
import { DetailsOperationsServiceComponent } from './components/details-operations-service/details-operations-service.component';
import { ReglerOperationDialogComponent } from './components/regler-operation-dialog/regler-operation-dialog.component';
import { DialogAddOperationServiceDetailsComponent } from './components/dialog-add-operation-service-details/dialog-add-operation-service-details.component';
import { DeleteLigneServiceComponent } from './components/delete-ligne-service/delete-ligne-service.component';



@NgModule({
  declarations: [
    OperationsServicesComponent,
    CrudOperationsServicesComponent,
    DetailsOperationsServiceComponent,
    ReglerOperationDialogComponent,
    DialogAddOperationServiceDetailsComponent,
    DeleteLigneServiceComponent
  ],
    imports: [
        CommonModule,
        SharedModule,

    ]
})
export class ServiceAutoModule { }
