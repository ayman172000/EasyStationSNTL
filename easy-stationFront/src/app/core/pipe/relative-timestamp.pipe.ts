import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'relativeTimestamp'
})
export class RelativeTimestampPipe implements PipeTransform {

  transform(value: Date): string {
    const now=new Date();
    const timestamp=new Date(value)
    const timestampDifference=now.getTime()-timestamp.getTime()

    const second=Math.floor(timestampDifference/1000);
    const minutes=Math.floor(second/60)
    const hours=Math.floor(second/60)
    if(second < 60) {
      return "A l\'instant"
    } else if(minutes < 60)
    {
      return `il y a ${minutes} min`
    }
    else if(hours < 24)
    {
      return `il y a ${hours} h`
    }
    return `Le ${timestamp.getDate().toString().padStart(2,'0')}/${(timestamp.getMonth()+1).toString().padStart(2,'0')}/${timestamp.getFullYear()} ${timestamp.getHours()}:${timestamp.getMinutes()}`;
  }

}
