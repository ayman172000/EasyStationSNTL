import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {SharedModule} from "../../_shared/shared/shared.module";
import { FicheVenteComponent } from './views/fiche-vente/fiche-vente.component';
import {NbContextMenuModule, NbStepperModule, NbTabsetModule} from "@nebular/theme";
import { SortiePompesComponent } from './views/sortie-pompes/sortie-pompes.component';
import { VenteDirectComponent } from './views/vente-direct/vente-direct.component';
import { FacturesComponent } from './views/factures/factures.component';
import { DevisComponent } from './views/devis/devis.component';
import { DialogDevisComponent } from './components/dialog-devis/dialog-devis.component';
import { DialogFactureComponent } from './components/dialog-facture/dialog-facture.component';
import { DialogSortiePompeComponent } from './components/dialog-sortie-pompe/dialog-sortie-pompe.component';
import { DetailsFacturesComponent } from './components/details-factures/details-factures.component';
import { DetailsDevisComponent } from './components/details-devis/details-devis.component';
import { DialogDetailsFacturesComponent } from './components/dialog-details-factures/dialog-details-factures.component';
import { DialogDetailsDevisComponent } from './components/dialog-details-devis/dialog-details-devis.component';
import {MatIconModule} from "@angular/material/icon";
import {MatFormFieldModule} from "@angular/material/form-field";
import {MatSelectModule} from "@angular/material/select";
import {MatInputModule} from "@angular/material/input";
import { FicheVenteDetailsComponent } from './components/fiche-vente-details/fiche-vente-details.component';
import {Ng2SmartTableModule} from "ng2-smart-table";
import { VigneteComponent } from './views/vignete/vignete.component';
import { ListVignettesComponent } from './views/list-vignettes/list-vignettes.component';
import { DialogNumberFactureComponent } from './components/dialog-number-facture/dialog-number-facture.component';



@NgModule({
  declarations: [
    FicheVenteComponent,
    SortiePompesComponent,
    VenteDirectComponent,
    FacturesComponent,
    DevisComponent,
    DialogDevisComponent,
    DialogFactureComponent,
    DialogSortiePompeComponent,
    DetailsFacturesComponent,
    DetailsDevisComponent,
    DialogDetailsFacturesComponent,
    DialogDetailsDevisComponent,
    FicheVenteDetailsComponent,
    VigneteComponent,
    ListVignettesComponent,
    DialogNumberFactureComponent
  ],
    imports: [
        CommonModule,
        SharedModule,
        NbContextMenuModule,
        Ng2SmartTableModule,
        NbTabsetModule,
    ]
})
export class VentesModule { }
