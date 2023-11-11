import {NgModule, Optional, SkipSelf} from '@angular/core';
import {PageNotFoundComponent} from "./page-not-found/page-not-found.component";
import {NbAccordionModule, NbButtonModule, NbCardModule} from "@nebular/theme";
import {FaqComponent} from "./faq/faq.component";
import {PermissionDeniedComponent} from "./permission-denied/permission-denied.component";


@NgModule({
  declarations: [
    PageNotFoundComponent,
    FaqComponent,
    PermissionDeniedComponent],
  imports: [
    NbCardModule,
    NbButtonModule,
    NbAccordionModule],
})
export class ViewsModule {
  constructor(
    @Optional()
    @SkipSelf()
      parentModule: ViewsModule
  ) {
    if (parentModule) {
      throw new Error('ViewsModule is already loaded. Import it in the AppModule only.');
    }
  }
}

