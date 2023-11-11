import {NgModule, Optional, SkipSelf} from '@angular/core';
import {CommonModule} from '@angular/common';
import {HomeComponent} from './components/home/home.component';
import {BrowserAnimationsModule} from "@angular/platform-browser/animations";
import {
    NbActionsModule,
    NbAlertModule,
    NbButtonModule,
    NbCardModule,
    NbCheckboxModule,
    NbContextMenuModule,
    NbDatepickerModule,
    NbDialogModule,
    NbFormFieldModule,
    NbIconModule,
    NbInputModule,
    NbLayoutModule,
    NbListModule,
    NbMenuModule,
    NbOptionModule,
    NbRouteTabsetModule,
    NbSelectModule,
    NbSidebarModule,
    NbSpinnerModule, NbStepperModule, NbTabsetModule,
    NbTooltipModule,
    NbUserModule, NbWindowModule
} from "@nebular/theme";
import {FormsModule, ReactiveFormsModule} from "@angular/forms";
import {RouterModule} from "@angular/router";
import {HttpClientModule} from "@angular/common/http";
import {LayoutModule} from "../../layout/layout.module";
import { ConfirmDeleteComponent } from './components/confirm-delete/confirm-delete.component';
import {Ng2SmartTableModule} from "ng2-smart-table";
import {MatIconModule} from "@angular/material/icon";
import {MatFormFieldModule} from "@angular/material/form-field";
import {MatSelectModule} from "@angular/material/select";
import {MatInputModule} from "@angular/material/input";
import {MatSortModule} from "@angular/material/sort";
import {MatRadioModule} from "@angular/material/radio";
import {MatButtonModule} from "@angular/material/button";
import {MatDialogModule} from "@angular/material/dialog";
import {MatBadgeModule} from "@angular/material/badge";
import {MatCardModule} from "@angular/material/card";
import {MatDividerModule} from "@angular/material/divider";
import {MatProgressSpinnerModule} from "@angular/material/progress-spinner";
import {MatStepperModule} from "@angular/material/stepper";
import {MatNativeDateModule} from "@angular/material/core";
import {MatDatepickerModule} from "@angular/material/datepicker";
import {MatPaginatorModule} from "@angular/material/paginator";
import {MatTableModule} from "@angular/material/table";
import { TableVideComponent } from './components/table-vide/table-vide.component';
import { ActionFicheComponent } from './components/home/compoenets/action-fiche/action-fiche.component';
import { BoxStockChifreComponent } from './components/home/compoenets/box-stock-chifre/box-stock-chifre.component';

@NgModule({
  imports: [
    BrowserAnimationsModule,
    FormsModule,
    HttpClientModule,
    ReactiveFormsModule,
    NbLayoutModule,
    NbRouteTabsetModule,
    NbIconModule,
    NbSidebarModule.forRoot(),
    NbMenuModule.forRoot(),
    RouterModule,
    NbCardModule,
    NbListModule,
    NbButtonModule,
    NbTooltipModule,
    NbActionsModule,
    NbUserModule,
    NbContextMenuModule,
    NbSpinnerModule,
    NbAlertModule,
    NbCheckboxModule,
    NbInputModule,
    NbSelectModule,
    NbOptionModule,
    NbDatepickerModule,
    NbDialogModule.forRoot(),
    NbWindowModule.forRoot(),
    NbFormFieldModule,
    Ng2SmartTableModule,
    MatIconModule,
    MatFormFieldModule,
    MatSelectModule,
    MatInputModule,

    MatTableModule,
    MatPaginatorModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatStepperModule,
    MatProgressSpinnerModule,
    MatDividerModule,
    MatCardModule,
    MatBadgeModule,
    MatDialogModule,
    MatIconModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatRadioModule,
    MatSortModule,
    LayoutModule,
    NbTabsetModule,
  ],
    exports: [
        // Modules
        CommonModule,
        BrowserAnimationsModule,
        FormsModule,
        ReactiveFormsModule,
        RouterModule,
        NbInputModule,
        NbCardModule,
        NbSelectModule,
        NbOptionModule,
        NbSpinnerModule,
        NbDatepickerModule,
        NbAlertModule,
        NbCheckboxModule,
        NbTooltipModule,
        NbButtonModule,
        NbDialogModule,
        NbFormFieldModule,
        NbIconModule,
        LayoutModule,
        NbStepperModule,

        MatTableModule,
        MatPaginatorModule,
        MatDatepickerModule,
        MatNativeDateModule,
        MatStepperModule,
        MatProgressSpinnerModule,
        MatDividerModule,
        MatCardModule,
        MatBadgeModule,
        MatDialogModule,
        MatIconModule,
        MatButtonModule,
        MatFormFieldModule,
        MatInputModule,
        MatSelectModule,
        MatRadioModule,
        MatSortModule,
        TableVideComponent,
    ],

  declarations: [
    HomeComponent,
    ConfirmDeleteComponent,
    TableVideComponent,
    ActionFicheComponent,
    BoxStockChifreComponent,
  ],

})
export class SharedModule {
  constructor(
    @Optional()
    @SkipSelf()
      parentModule: SharedModule
  ) {
    if (parentModule) {
      throw new Error('SharedModule is already loaded. Import it in the AppModule only.');
    }
  }
}
