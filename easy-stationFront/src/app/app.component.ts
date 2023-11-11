import {Component} from '@angular/core';
import {NbIconLibraries} from "@nebular/theme";

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent {
  title = 'Easy-Station';

  constructor(private iconLibraries: NbIconLibraries) {
    this.iconLibraries.registerFontPack('ri', {iconClassPrefix: 'ri'});
    this.iconLibraries.setDefaultPack('ri');
  }
}
