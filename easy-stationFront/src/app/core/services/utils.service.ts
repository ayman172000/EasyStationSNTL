import {Injectable} from '@angular/core';
import {Router} from "@angular/router";
import {NbToastrService} from "@nebular/theme";
import {format, parseISO} from "date-fns";

@Injectable({
  providedIn: 'root'
})
export class UtilsService {
  public hintRegex!: Map<string, string>;

  constructor(private readonly router: Router, private readonly nbToastrService: NbToastrService) {
    this.fillHintRegexMap()
  }

  redirectTo(route: string): void {
    this.router.navigateByUrl(route);
  }


  displayWarning(message: string, title: string): void {
    this.nbToastrService.show(message, title, {
      status: 'warning',
      duration: 5000,
      preventDuplicates: true,
      icon: 'alert-line',
      destroyByClick: true,
    });
  }

  displayInfo(message: string, title: string): void {
    this.nbToastrService.show(message, title, {
      status: 'info',
      duration: 5000,
      icon: 'error-warning-line',
      destroyByClick: true,
      preventDuplicates: true
    });
  }

  displayError(message: string, title: string): void {
    this.nbToastrService.show(message, title, {
      status: 'danger',
      duration: 10000,
      icon: 'spam-2-line',
      destroyByClick: true,
      preventDuplicates: true
    });
  }

  displaySucess(message: string, title: string): void {
    this.nbToastrService.show(message, title, {
      status: 'success',
      duration: 5000,
      icon: 'checkbox-circle-line',
      destroyByClick: true,
      preventDuplicates: true
    });
  }

  formatBytes(bytes: any, decimals: any) {
    if (bytes === 0) {
      return '0 Bytes';
    }
    const k = 1024;
    const dm = decimals <= 0 ? 0 : decimals || 2;
    const sizes = ['Bytes', 'KB', 'MB', 'GB', 'TB', 'PB', 'EB', 'ZB', 'YB'];
    const i = Math.floor(Math.log(bytes) / Math.log(k));
    return parseFloat((bytes / Math.pow(k, i)).toFixed(dm)) + ' ' + sizes[i];
  }

  downloadFile(base64Data: string, fileName: string, fileExtension: string) {

    let byteCharacters = atob(base64Data);
    let byteNumbers = new Array(byteCharacters.length);
    for (let i = 0; i < byteCharacters.length; i++) {
      byteNumbers[i] = byteCharacters.charCodeAt(i);
    }
    const uint8Array = new Uint8Array(byteNumbers);

    // Create a Blob object from the buffer with the specified file type
    const blob = new Blob([uint8Array], {type: `application/${fileExtension}`});

    // Create a download link for the Blob object
    const link = document.createElement('a');
    link.href = URL.createObjectURL(blob);
    link.download = `${fileName}.${fileExtension}`;
    link.click();
  }

  fillHintRegexMap() {
    this.hintRegex = new Map<string, string>();
    this.hintRegex.set("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}", "example123@example.com")
    this.hintRegex.set("\\d{2}/\\d{2}/\\d{4}", "dd/mm/yyyy")
    this.hintRegex.set("^\\d+\\.\\d$", "14.34")
    this.hintRegex.set("\d{2}[a-zA-Z0-9]{2}\d{5}\d{5}[a-zA-Z0-9]{11}\d{2}", "12AB12345000000000012")
    this.hintRegex.set("^[A-Z][a-z]*([\\s-][A-Z][a-z]*)*$", "Ahmed Mansouri")
  }

  getHint(regex: string): string {
    return <string>this.hintRegex.get(regex)
  }

  delayExecution(delay: number, callback: () => void) {
    setTimeout(callback, delay);
  }

  parseDate(value : Date | string):Date | null {
    return parseDate(value)
  }

  formatDate(value: Date, theFormat='yyyy-MM-dd'): string {
    const dValue=this.parseDate(value)
    return dValue ? format(dValue,theFormat): ""
  }

}

export const parseDate=(value : Date | string)=>{
  let sValue:string
  if(value!=null && value instanceof Date){
    sValue=(value as Date).toISOString()
  }else {
    sValue=value as string
  }
  return sValue ? parseISO(sValue) : null
}


