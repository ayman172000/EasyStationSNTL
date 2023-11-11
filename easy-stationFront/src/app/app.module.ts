import {LOCALE_ID, NgModule} from '@angular/core';
import {BrowserModule} from '@angular/platform-browser';
import localeFr from '@angular/common/locales/fr';
import {AppRoutingModule} from './app-routing.module';
import {AppComponent} from './app.component';
import {BrowserAnimationsModule} from "@angular/platform-browser/animations";
import {registerLocaleData} from "@angular/common";
import {NbButtonModule, NbLayoutModule, NbSidebarModule, NbThemeModule, NbToastrModule} from "@nebular/theme";
import {LayoutModule} from "./layout/layout.module";
import {FeaturesModule} from "./features/features.module";
import {CoreModule} from "./core/core.module";
import {ViewsModule} from "./views/views.module";
import {JWT_OPTIONS, JwtHelperService} from "@auth0/angular-jwt";
import {HTTP_INTERCEPTORS} from "@angular/common/http";
import {MyHttpInterceptorService} from "./core/services/my-http-interceptor.service";

@NgModule({
  declarations: [
    AppComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    BrowserAnimationsModule,
    NbThemeModule.forRoot({name: 'easy-station'}),
    NbLayoutModule,
    NbToastrModule.forRoot(),
    NbSidebarModule.forRoot(),
    NbButtonModule,
    LayoutModule,
    FeaturesModule,
    ViewsModule,
    CoreModule

  ],
  providers: [{provide: LOCALE_ID, useValue: 'fr_FR'},
    { provide: JWT_OPTIONS, useValue: JWT_OPTIONS },
    JwtHelperService],
  bootstrap: [AppComponent]
})
export class AppModule {
  constructor() {
    registerLocaleData(localeFr);
  }
}
