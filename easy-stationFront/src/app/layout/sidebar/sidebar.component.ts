import { Component, OnInit } from '@angular/core';
import {NbMenuItem} from "@nebular/theme";
import {MenuService} from "../../core/services/menu.service";

@Component({
  selector: 'easy-station-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.scss']
})
export class SidebarComponent implements OnInit {

  items: NbMenuItem[] = [];

  constructor(private menuService: MenuService) {}

  ngOnInit(): void {
    this.menuService.init();
    this.items= this.menuService.getMenuItems();
  }
}
