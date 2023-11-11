import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {CrudFournisseurComponent} from "./components/crud-fournisseur/crud-fournisseur.component";
import {GestionFournisseurComponent} from "./views/gestion-fournisseur/gestion-fournisseur.component";
import {SharedModule} from "../../_shared/shared/shared.module";
import { ProduitsServicesComponent } from './views/produits-services/produits-services.component';
import { CrudProduitsServicesComponent } from './components/crud-produits-services/crud-produits-services.component';
import { GestionStockDepotComponent } from './views/gestion-stock-depot/gestion-stock-depot.component';
import { StockComponent } from './views/stock/stock.component';
import { GestionCommandeComponent } from './views/gestion-commande/gestion-commande.component';
import { InitCommandeComponent } from './components/init-commande/init-commande.component';
import {NbContextMenuModule} from "@nebular/theme";
import { DetailsCommandeComponent } from './components/details-commande/details-commande.component';
import { CrudLigneCommandeComponent } from './components/crud-ligne-commande/crud-ligne-commande.component';
import { DepoterLigneCommandeComponent } from './components/depoter-ligne-commande/depoter-ligne-commande.component';
import { DialogVenteDirectCommandeComponent } from './components/dialog-vente-direct-commande/dialog-vente-direct-commande.component';
import { InfoCommandeComponent } from './components/info-commande/info-commande.component';
import { CrudDepotComponent } from './components/crud-depot/crud-depot.component';
import { CompteFournisseurComponent } from './components/compte-fournisseur/compte-fournisseur.component';
import {Ng2SmartTableModule} from "ng2-smart-table";
import { FournisseurCompteFormsComponent } from './components/fournisseur-compte-forms/fournisseur-compte-forms.component';
import { OperationFournisseurAccountsComponent } from './components/operation-fournisseur-accounts/operation-fournisseur-accounts.component';



@NgModule({
    declarations: [CrudFournisseurComponent, GestionFournisseurComponent, ProduitsServicesComponent, CrudProduitsServicesComponent, GestionStockDepotComponent, StockComponent, GestionCommandeComponent, InitCommandeComponent, DetailsCommandeComponent, CrudLigneCommandeComponent, DepoterLigneCommandeComponent, DialogVenteDirectCommandeComponent, InfoCommandeComponent, CrudDepotComponent, CompteFournisseurComponent, FournisseurCompteFormsComponent, OperationFournisseurAccountsComponent],
    exports: [
        OperationFournisseurAccountsComponent
    ],
    imports: [
        CommonModule,
        SharedModule,
        NbContextMenuModule,
        Ng2SmartTableModule
    ]
})
export class InventaireModule { }
