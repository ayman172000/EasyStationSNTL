import {NgModule, Optional, SkipSelf} from '@angular/core';
import { CommonModule } from '@angular/common';
import { FooterComponent } from './footer/footer.component';
import { HeaderComponent } from './header/header.component';
import { LoadingComponent } from './loading/loading.component';
import { NavbarComponent } from './navbar/navbar.component';
import { SidebarComponent } from './sidebar/sidebar.component';
import {
    NbActionsModule,
    NbCardModule,
    NbContextMenuModule,
    NbIconModule, NbLayoutModule,
    NbMenuModule, NbSidebarModule,
    NbUserModule
} from "@nebular/theme";
import { RouterModule } from '@angular/router';
import { LoginTemplateComponent } from './login-template/login-template.component';
import { ApplicationComponent } from './application/application.component';



@NgModule({
    declarations: [
        FooterComponent,
        HeaderComponent,
        LoadingComponent,
        NavbarComponent,
        SidebarComponent,
        LoginTemplateComponent,
        ApplicationComponent
    ],
  exports: [
    HeaderComponent,
    SidebarComponent,
    FooterComponent,
    LoadingComponent
  ],
    imports: [
        NbCardModule,
        NbMenuModule.forRoot(),
        NbIconModule,
        RouterModule,
        NbActionsModule,
        NbUserModule,
        CommonModule,
        NbContextMenuModule,
        NbLayoutModule,
        NbSidebarModule
    ],
  providers: [],
})
export class LayoutModule {
  constructor(
    @Optional()
    @SkipSelf()
      parentModule: LayoutModule
  ) {
    if (parentModule){
      throw new Error('LayoutModule is already loaded. Import it in the AppModule only.');
    }
  }
}
