import {APP_INITIALIZER, NgModule, Optional, SkipSelf} from '@angular/core';
import {CommonModule} from '@angular/common';
import { RelativeTimestampPipe } from './pipe/relative-timestamp.pipe';
import {initializeKeycloak} from "./init";
import {KeycloakService} from "keycloak-angular";

const keycloakServiceProvider={
  provide:APP_INITIALIZER,
  useFactory:initializeKeycloak,
  deps: [KeycloakService],
  multi:true
}

@NgModule({
  declarations: [
    RelativeTimestampPipe
  ],
  imports: [
    CommonModule
  ],
  providers: [keycloakServiceProvider,KeycloakService]
})
export class CoreModule {
  constructor(
    @Optional()
    @SkipSelf()
      parentModule: CoreModule
  ) {
    if (parentModule) {
      throw new Error('CoreModule is already loaded. Import it in the AppModule only.');
    }
  }
}
