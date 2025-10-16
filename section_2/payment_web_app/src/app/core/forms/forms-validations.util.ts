import { AbstractControl, ValidatorFn, ValidationErrors } from '@angular/forms';

export function noWhitespaceValidator(): ValidatorFn {
  return (control: AbstractControl): ValidationErrors | null => {
    const isWhitespace = (control.value || '').trim().length === 0;
    const isValid = !isWhitespace;
    return isValid ? null : { 'whitespace': true };
  };
}

export function notDecimalValidator(): ValidatorFn {
  return (control: AbstractControl): ValidationErrors | null => {
    const value = control.value;

    if (value === null || value === undefined || value === '') {
      return null; // Don't validate empty values, use Validators.required if needed
    }

    // Check if the value contains a decimal point
    if (String(value).includes('.')) {
      return { notDecimal: true }; // Return an error object if a decimal is found
    }

    // Optionally, you can also check if it's a valid integer
    if (isNaN(Number(value)) || !Number.isInteger(Number(value))) {
      return { notDecimal: true }; // Or a more specific error like 'notInteger'
    }

    return null; // Return null if the value is valid (no decimal)
  };
}
