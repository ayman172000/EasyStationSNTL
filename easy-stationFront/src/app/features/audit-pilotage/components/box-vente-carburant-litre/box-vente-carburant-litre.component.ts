import {Component, Input, OnChanges, OnInit, SimpleChanges} from '@angular/core';
import {VenteCarburantAnalytics, VenteCarburantByType} from "../../views/pilotage/pilotage.component";

@Component({
  selector: 'easy-station-box-vente-carburant-litre',
  templateUrl: './box-vente-carburant-litre.component.html',
  styleUrls: ['./box-vente-carburant-litre.component.scss']
})
export class BoxVenteCarburantLitreComponent implements OnChanges {

  @Input()
  loading!: boolean;

  @Input()
  venteCarburant!: VenteCarburantByType[];
  @Input()
  venteCarburantPrev!: VenteCarburantByType[];

  value=0
  percent=0

  constructor() {
  }

  ngOnChanges(changes: SimpleChanges) {
    if(changes.venteCarburant || changes.venteCarburantPrev)
    {
      const valuePrev = this.venteCarburantPrev.length
      this.percent = (this.value - valuePrev) / valuePrev === Infinity ? 1 : (this.value - valuePrev) / valuePrev;
    }
  }


}
