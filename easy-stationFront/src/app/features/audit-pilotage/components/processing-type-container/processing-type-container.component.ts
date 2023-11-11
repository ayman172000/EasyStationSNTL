import {Component, Input, OnChanges, SimpleChanges} from '@angular/core';

@Component({
  selector: 'easyy-station-processing-type-container',
  templateUrl: './processing-type-container.component.html',
  styleUrls: ['./processing-type-container.component.scss']
})
export class ProcessingTypeContainerComponent implements OnChanges {
  @Input()
  loading: boolean = true;

  @Input()
  getAttachmentCountCurrent!: any[];
  @Input()
  getAttachmentCountPrevious!: any[];

  basketCount: number = 0;
  uploadCount: number = 0;
  inputCount: number = 0;

  basketPercentChange: number = 0;
  uploadPercentChange: number = 0;
  inputPercentChange: number = 0;

  constructor() {
  }

  ngOnChanges(changes: SimpleChanges) {
    this.basketCount = this.countProcessingType(this.getAttachmentCountCurrent, "BASKET");
    this.uploadCount = this.countProcessingType(this.getAttachmentCountCurrent, "UPLOAD");
    this.inputCount = this.countProcessingType(this.getAttachmentCountCurrent, "INPUT");

    const basketCountPrev = this.countProcessingType(this.getAttachmentCountPrevious, "BASKET");
    const uploadCountPrev = this.countProcessingType(this.getAttachmentCountPrevious, "UPLOAD");
    const inputCountPrev = this.countProcessingType(this.getAttachmentCountPrevious, "INPUT");

    this.basketPercentChange = (this.basketCount - basketCountPrev) / basketCountPrev === Infinity ? 1 : (this.basketCount - basketCountPrev) / basketCountPrev;
    this.uploadPercentChange = (this.uploadCount - uploadCountPrev) / uploadCountPrev === Infinity ? 1 : (this.uploadCount - uploadCountPrev) / uploadCountPrev;
    this.inputPercentChange = (this.inputCount - inputCountPrev) / inputCountPrev === Infinity ? 1 : (this.inputCount - inputCountPrev) / inputCountPrev;
  }


  countProcessingType(attachmentCount: any[], origin: string): number {
    let count = 0;
    attachmentCount.forEach((item) => {
      if (item.origin === origin) {
        count++;
      }
    });

    return count;
  }

}
