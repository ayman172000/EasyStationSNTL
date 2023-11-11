import {Component, Input, OnInit} from '@angular/core';

@Component({
  selector: 'easy-station-box-stock-commande',
  templateUrl: './box-stock-chifre.component.html',
  styleUrls: ['./box-stock-chifre.component.scss']
})
export class BoxStockChifreComponent implements OnInit {
  @Input()title!: string;
  @Input()value!: number;

  constructor() { }

  ngOnInit(): void {
  }

}
