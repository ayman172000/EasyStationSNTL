import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {SharedModule} from "../../_shared/shared/shared.module";
import {AuthentificationComponent} from "./views/authentification/authentification.component";



@NgModule({
  declarations: [
    AuthentificationComponent
  ],
  imports: [
    CommonModule,
    SharedModule
  ]
})
export class SsoModule { }
