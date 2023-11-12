import {NgModule} from '@angular/core';
import {RouterModule, Routes} from '@angular/router';
import {HomeComponent} from "./_shared/shared/components/home/home.component";
import {PageNotFoundComponent} from "./views/page-not-found/page-not-found.component";
import {ReservoirComponent} from "./features/gestion-carburant/views/reservoir/reservoir.component";
import {PompeComponent} from "./features/gestion-carburant/views/pompe/pompe.component";
import {CarburantComponent} from "./features/gestion-carburant/views/carburant/carburant.component";
import {
  GestionFournisseurComponent
} from "./features/inventaire/views/gestion-fournisseur/gestion-fournisseur.component";
import {GestionPompisteComponent} from "./features/HR/views/gestion-pompiste/gestion-pompiste.component";
import {GestionOperateurComponent} from "./features/HR/views/gestion-operateur/gestion-operateur.component";
import {ProduitsServicesComponent} from "./features/inventaire/views/produits-services/produits-services.component";
import {GestionClientsComponent} from "./features/gestion-clients/views/gestion-clients/gestion-clients.component";
import {GestionParcAutoComponent} from "./features/gestion-clients/views/gestion-parc-auto/gestion-parc-auto.component";
import {
  GestionStockDepotComponent
} from "./features/inventaire/views/gestion-stock-depot/gestion-stock-depot.component";
import {StockComponent} from "./features/inventaire/views/stock/stock.component";
import {GestionCommandeComponent} from "./features/inventaire/views/gestion-commande/gestion-commande.component";
import {DetailsCommandeComponent} from "./features/inventaire/components/details-commande/details-commande.component";
import {
  OperationsServicesComponent
} from "./features/service-auto/views/operations-services/operations-services.component";
import {
  DetailsOperationsServiceComponent
} from "./features/service-auto/components/details-operations-service/details-operations-service.component";
import {AuthentificationComponent} from "./features/sso/views/authentification/authentification.component";
import {ApplicationComponent} from "./layout/application/application.component";
import {FicheVenteComponent} from "./features/ventes/views/fiche-vente/fiche-vente.component";
import {SortiePompesComponent} from "./features/ventes/views/sortie-pompes/sortie-pompes.component";
import {VenteDirectComponent} from "./features/ventes/views/vente-direct/vente-direct.component";
import {FacturesComponent} from "./features/ventes/views/factures/factures.component";
import {DevisComponent} from "./features/ventes/views/devis/devis.component";
import {ComptesClientsComponent} from "./features/gestion-clients/components/comptes-clients/comptes-clients.component";
import {DetailsFacturesComponent} from "./features/ventes/components/details-factures/details-factures.component";
import {DetailsDevisComponent} from "./features/ventes/components/details-devis/details-devis.component";
import {EmployeAccountComponent} from "./features/HR/component/employe-account/employe-account.component";
import {ParametreModule} from "./features/Parametre/parametre.module";
import {ParametreComponent} from "./features/Parametre/Views/parametre/parametre.component";
import {
  FicheVenteDetailsComponent
} from "./features/ventes/components/fiche-vente-details/fiche-vente-details.component";
import { ChangementDesPrixHistoryComponent } from './features/gestion-carburant/components/changement-des-prix-history/changement-des-prix-history.component';
import {AuthenticationGuard} from "./core/guards/authentication.guard";
import {PilotageComponent} from "./features/audit-pilotage/views/pilotage/pilotage.component";
import {
  CompteFournisseurComponent
} from "./features/inventaire/components/compte-fournisseur/compte-fournisseur.component";
import {VigneteComponent} from "./features/ventes/views/vignete/vignete.component";
import {ListVignettesComponent} from "./features/ventes/views/list-vignettes/list-vignettes.component";

const routes: Routes = [
  // { path: '', redirectTo: 'login', pathMatch: 'full' },
  // {
  //   path: 'login', component: AuthentificationComponent,
  //   children: [
  //     {path: '', component: AuthentificationComponent}
  //   ]
  // },
  //{ path: '', redirectTo: 'easy-station', pathMatch: 'full' },
  //{ path: 'easy-station', component: ApplicationComponent,canActivate:[AuthenticationGuard], children: [
  {path: "", component: HomeComponent,canActivate:[AuthenticationGuard]},
  {path: "home", component: HomeComponent,canActivate:[AuthenticationGuard]},
  {path: "reservoirs", component: ReservoirComponent,canActivate:[AuthenticationGuard]},
  {path: "pompes", component: PompeComponent,canActivate:[AuthenticationGuard]},
  {path: "carburants", component: CarburantComponent,canActivate:[AuthenticationGuard]},
  {path: "changement-prix", component: ChangementDesPrixHistoryComponent,canActivate:[AuthenticationGuard]},
  {path: "fournisseurs", component: GestionFournisseurComponent,canActivate:[AuthenticationGuard]},
  {path: "fournisseurs/comptes/:id", component: CompteFournisseurComponent,canActivate:[AuthenticationGuard]},
  {path: "pompistes", component: GestionPompisteComponent,canActivate:[AuthenticationGuard]},
  {path: "operateurs", component: GestionOperateurComponent,canActivate:[AuthenticationGuard]},
  {path: "emloyee/compte/:id", component: EmployeAccountComponent,canActivate:[AuthenticationGuard]},
  {path: "produits-services", component: ProduitsServicesComponent,canActivate:[AuthenticationGuard]},
  {path: "comptes-clients", component: GestionClientsComponent,canActivate:[AuthenticationGuard]},
  {path: "comptes-clients/client/:id", component: ComptesClientsComponent,canActivate:[AuthenticationGuard]},
  {path: "parc-auto", component: GestionParcAutoComponent,canActivate:[AuthenticationGuard]},
  {path: "parc-auto/client/:id", component: GestionParcAutoComponent,canActivate:[AuthenticationGuard]},
  {path: "stock-depot", component: GestionStockDepotComponent,canActivate:[AuthenticationGuard]},
  {path: "stocks/depots/:id", component: StockComponent,canActivate:[AuthenticationGuard]},
  {path: "commandes", component: GestionCommandeComponent,canActivate:[AuthenticationGuard]},
  {path: "commandes/fournisseurs/:fid", component: GestionCommandeComponent,canActivate:[AuthenticationGuard]},
  {path: "commandes/details/:id", component: DetailsCommandeComponent,canActivate:[AuthenticationGuard]},
  {path: "operations-services", component: OperationsServicesComponent,canActivate:[AuthenticationGuard]},
  {path: "operations-services/voiture/:vid", component: OperationsServicesComponent,canActivate:[AuthenticationGuard]},
  {path: "operations-services/details/:id", component: DetailsOperationsServiceComponent,canActivate:[AuthenticationGuard]},
  {path: "fiche-vente", component: FicheVenteComponent,canActivate:[AuthenticationGuard]},
  {path: "fiche-vente/details/:id", component: FicheVenteDetailsComponent,canActivate:[AuthenticationGuard]},
  //{path: "sortie-pompes", component: SortiePompesComponent,canActivate:[AuthenticationGuard]},
  {path: "vente-direct", component: VenteDirectComponent,canActivate:[AuthenticationGuard]},
  {path: "factures", component: FacturesComponent,canActivate:[AuthenticationGuard]},
  {path: "factures/details/:id", component: DetailsFacturesComponent,canActivate:[AuthenticationGuard]},
  {path: "devis", component: DevisComponent,canActivate:[AuthenticationGuard]},
  {path: "devis/details/:id", component: DetailsDevisComponent,canActivate:[AuthenticationGuard]},
  {path: "parametre", component: ParametreComponent,canActivate:[AuthenticationGuard]},
  {path: "vignette", component: VigneteComponent,canActivate:[AuthenticationGuard]},
  {path: "vignette/:id", component: VigneteComponent,canActivate:[AuthenticationGuard]},
  {path: "vignette_list", component: ListVignettesComponent,canActivate:[AuthenticationGuard]},
  {path: "pilotage", component: PilotageComponent,canActivate:[AuthenticationGuard]},
  {path: '**', pathMatch: 'full', component: PageNotFoundComponent},
];

@NgModule({
  imports: [RouterModule.forRoot(routes, {onSameUrlNavigation: 'reload',useHash : true})],
  exports: [RouterModule]
})
export class AppRoutingModule {
}

