import {Component} from '@angular/core';
import {UtilsService} from "../../core/services/utils.service";

@Component({
  selector: 'easy-station-page-not-found',
  templateUrl: './page-not-found.component.html',
  styleUrls: ['./page-not-found.component.scss']
})
export class PageNotFoundComponent {

  constructor(private utilsService: UtilsService) {
  }

  goToHome() {
    this.utilsService.redirectTo('');
  }
}
