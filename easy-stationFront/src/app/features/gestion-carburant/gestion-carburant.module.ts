import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {ReservoirComponent} from "./views/reservoir/reservoir.component";
import {SharedModule} from "../../_shared/shared/shared.module";
import { PompeComponent } from './views/pompe/pompe.component';
import { CrudPompeComponent } from './components/crud-pompe/crud-pompe.component';
import { CarburantComponent } from './views/carburant/carburant.component';
import { CrudReservoirComponent } from './components/crud-reservoir/crud-reservoir.component';
import { CrudCarburantComponent } from './components/crud-carburant/crud-carburant.component';
import { DialogChangementDesPrixComponent } from './components/dialog-changement-des-prix/dialog-changement-des-prix.component';
import { ChangementDesPrixHistoryComponent } from './components/changement-des-prix-history/changement-des-prix-history.component';
import {Ng2SmartTableModule} from "ng2-smart-table";



@NgModule({
  declarations: [ReservoirComponent, PompeComponent, CrudPompeComponent, CarburantComponent, CrudReservoirComponent, CrudCarburantComponent, DialogChangementDesPrixComponent, ChangementDesPrixHistoryComponent],
    imports: [
        CommonModule,
        SharedModule,
        Ng2SmartTableModule
    ]
})
export class GestionCarburantModule { }
