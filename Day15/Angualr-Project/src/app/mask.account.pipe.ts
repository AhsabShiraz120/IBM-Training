import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'maskAccount'
})
export class MaskAccountPipe implements PipeTransform {
  transform(value: string | number | null | undefined, visibleDigits = 4, maskChar = '*'): string {
    if (value === null || value === undefined) {
      return '';
    }

    const str = String(value).trim();
    if (!str) {
      return '';
    }

    const length = str.length;
    if (visibleDigits < 0) {
      visibleDigits = 0;
    }
    if (visibleDigits >= length) {
      return str;
    }

    const maskedSection = maskChar.repeat(length - visibleDigits);
    return `${maskedSection}${str.slice(-visibleDigits)}`;
  }
}
