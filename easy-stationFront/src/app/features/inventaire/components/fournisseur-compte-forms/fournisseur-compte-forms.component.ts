import {Component, Input, OnInit} from '@angular/core';

@Component({
  selector: 'easy-station-fournisseur-compte-forms',
  templateUrl: './fournisseur-compte-forms.component.html',
  styleUrls: ['./fournisseur-compte-forms.component.scss']
})
export class FournisseurCompteFormsComponent implements OnInit {

  @Input() fournisseurId!:number
  constructor() { }

  ngOnInit(): void {
  }

}
