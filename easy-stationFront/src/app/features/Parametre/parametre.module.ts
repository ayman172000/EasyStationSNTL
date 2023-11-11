import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ParametreComponent } from './Views/parametre/parametre.component';
import {SharedModule} from "../../_shared/shared/shared.module";



@NgModule({
  declarations: [
    ParametreComponent
  ],
  imports: [
    CommonModule,
    SharedModule
  ]
})
export class ParametreModule { }
