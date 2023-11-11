import {Component, Input, OnInit} from '@angular/core';
import {Router} from "@angular/router";

@Component({
  selector: 'easy-station-action-fiche',
  templateUrl: './action-fiche.component.html',
  styleUrls: ['./action-fiche.component.scss']
})
export class ActionFicheComponent implements OnInit {

  @Input() rowData: any;

  constructor(private router:Router) { }

  ngOnInit(): void {
  }

  goToDetails() {
    this.router.navigateByUrl("fiche-vente/details/"+this.rowData.ficheId)
  }
}
