import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import {
  AbstractControl,
  AsyncValidatorFn,
  FormArray,
  FormBuilder,
  FormGroup,
  ReactiveFormsModule,
  ValidationErrors,
  Validators,
} from '@angular/forms';
import { Observable, of } from 'rxjs';
import { delay } from 'rxjs/operators';

@Component({
  selector: 'app-loginform',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './loginform.html',
  styleUrls: ['./loginform.css'],
})
export class Loginform {
  form: FormGroup;
  accountList = ['Checking', 'Savings', 'Salary'];
  existingAccounts = ['Savings', 'Current', 'Business'];
  availableBalance = 5000;

  constructor(private fb: FormBuilder) {
    this.form = this.fb.group(
      {
        userName: ['', [Validators.required, Validators.minLength(3)]],
        password: ['', [Validators.required, Validators.minLength(6)]],
        fromAccount: ['Checking', Validators.required],
        toAccount: [
          '',
          {
            validators: [Validators.required],
            asyncValidators: [this.accountExistsAsyncValidator()],
            updateOn: 'blur',
          },
        ],
        amount: [null, [Validators.required, Validators.min(100)], [this.balanceAsyncValidator()]],
        beneficiaries: this.fb.array([this.createBeneficiaryGroup()]),
      },
      {
        validators: [this.preventSameAccountValidator()],
      }
    );
  }

  get beneficiaries(): FormArray<FormGroup> {
    return this.form.get('beneficiaries') as FormArray<FormGroup>;
  }

  get field() {
    return this.form.controls;
  }

  createBeneficiaryGroup(): FormGroup {
    return this.fb.group({
      name: ['', Validators.required],
      account: [
        '',
        {
          validators: [Validators.required],
          asyncValidators: [this.accountExistsAsyncValidator()],
          updateOn: 'blur',
        },
      ],
    });
  }

  addBeneficiary(): void {
    this.beneficiaries.push(this.createBeneficiaryGroup());
  }

  removeBeneficiary(index: number): void {
    if (this.beneficiaries.length > 1) {
      this.beneficiaries.removeAt(index);
    }
  }

  submit(): void {
    this.form.markAllAsTouched();

    if (this.form.invalid) {
      return;
    }

    alert('Transfer request sent successfully.');
    this.resetForm();
  }

  resetForm(): void {
    this.form.reset({ fromAccount: 'Checking' });
    this.beneficiaries.clear();
    this.addBeneficiary();
  }

  preventSameAccountValidator() {
    return (group: AbstractControl): ValidationErrors | null => {
      const from = group.get('fromAccount')?.value;
      const to = group.get('toAccount')?.value;
      if (from && to && from === to) {
        return { sameAccount: true };
      }
      return null;
    };
  }

  accountExistsAsyncValidator(): AsyncValidatorFn {
    return (control: AbstractControl): Observable<ValidationErrors | null> => {
      if (!control.value) {
        return of(null);
      }
      const exists = this.existingAccounts.includes(control.value);
      return of(exists ? null : { accountNotFound: true }).pipe(delay(500));
    };
  }

  balanceAsyncValidator(): AsyncValidatorFn {
    return (control: AbstractControl): Observable<ValidationErrors | null> => {
      if (control.value == null || control.value === '') {
        return of(null);
      }
      const amount = Number(control.value);
      return of(amount <= this.availableBalance ? null : { insufficientBalance: true }).pipe(delay(500));
    };
  }

  getError(control: AbstractControl | null, error: string): boolean {
    return !!(control && control.touched && control.invalid && control.errors?.[error]);
  }
}
