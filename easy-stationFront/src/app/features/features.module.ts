import {NgModule, Optional, SkipSelf} from '@angular/core';
import {CommonModule} from '@angular/common';
import {SharedModule} from "../_shared/shared/shared.module";
import {GestionCarburantModule} from "./gestion-carburant/gestion-carburant.module";
import {InventaireModule} from "./inventaire/inventaire.module";
import {HrModule} from "./HR/hr.module";
import {GestionClientModule} from "./gestion-clients/gestion-client.module";
import {ServiceAutoModule} from "./service-auto/service-auto.module";
import {SsoModule} from "./sso/sso.module";
import {VentesModule} from "./ventes/ventes.module";
import {AuditPilotageModule} from "./audit-pilotage/audit-pilotage.module";

@NgModule({
  declarations: [
  ],
  exports: [],
  imports: [
    CommonModule,
    SharedModule,
    GestionCarburantModule,
    InventaireModule,
    HrModule,
    GestionClientModule,
    ServiceAutoModule,
    SsoModule,
    VentesModule,
    AuditPilotageModule
  ]
})
export class FeaturesModule {

  constructor(
    @Optional()
    @SkipSelf()
      parentModule: FeaturesModule
  ) {
    if (parentModule) {
      throw new Error('FeaturesModule is already loaded. Import it in the AppModule only.');
    }
  }
}
