import {Component, Input, OnInit} from '@angular/core';
import {Voiture} from "../../../../core/models/gestion-clients.model";

@Component({
  selector: 'easy-station-details-voiture',
  templateUrl: './details-voiture.component.html',
  styleUrls: ['./details-voiture.component.scss']
})
export class DetailsVoitureComponent implements OnInit {
  @Input()
  voiture!:Voiture
  hybride: string='non';
  constructor() { }

  ngOnInit(): void {
    if(this.voiture.hybride)
      this.hybride="oui"
  }

}
