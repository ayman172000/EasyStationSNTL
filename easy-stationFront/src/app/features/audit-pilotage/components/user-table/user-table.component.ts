import {Component, ElementRef, Input, OnInit, ViewChild} from '@angular/core';
import html2canvas from 'html2canvas';

@Component({
  selector: 'easyy-station-user-table',
  templateUrl: './user-table.component.html',
  styleUrls: ['./user-table.component.scss']
})
export class UserTableComponent implements OnInit {
  @ViewChild("screen") screen!: ElementRef;
  @ViewChild("canvas") canvas!: ElementRef;
  @ViewChild("downloadLink") downloadLink!: ElementRef;
  @Input()
  getUsersRequestsCount: any[] = []

  constructor() {
  }

  ngOnInit(): void {
  }

  downloadImage() {

    html2canvas(this.screen.nativeElement).then(canvas => {
      this.canvas.nativeElement.src = canvas.toDataURL();
      this.downloadLink.nativeElement.href = canvas.toDataURL("image/png");
      this.downloadLink.nativeElement.download = "initiateur.png";
      this.downloadLink.nativeElement.click();
    });
  }
}
