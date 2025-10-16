import { Component, OnInit, output } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { noWhitespaceValidator, notDecimalValidator } from '../../core/forms/forms-validations.util';
import { Router } from '@angular/router';
import { PaymentDetail } from '../../core/models/payment-detail.model';

@Component({
  selector: 'app-payment-form-detail',
  imports: [ReactiveFormsModule],
  templateUrl: './payment-form-detail.html',
  styleUrl: './payment-form-detail.css'
})
export class PaymentFormDetail implements OnInit {

  public paymentDetailEmitted = output<PaymentDetail>();

  public paymentDetailForm!: FormGroup<{
    phoneNumberOrigin: FormControl<string>,
    keyValueDestination: FormControl<string>,
    value: FormControl<string>,
    finalResultSpected: FormControl<string>,
    initPaymentTime: FormControl<number>,
    debitPaymentTime: FormControl<number>,
    creditPaymentTime: FormControl<number>,
    paymentResultTime: FormControl<number>,
  }>;

  constructor(private router: Router) { }

  public ngOnInit(): void {
    this.createForm();
  }

  private createForm(): void {
    this.paymentDetailForm = new FormGroup({
      phoneNumberOrigin: new FormControl<string>('', { validators: [Validators.required, noWhitespaceValidator()], nonNullable: true }),
      keyValueDestination: new FormControl<string>('', { validators: [Validators.required, noWhitespaceValidator()], nonNullable: true }),
      value: new FormControl<string>('', { validators: [Validators.required, noWhitespaceValidator()], nonNullable: true }),
      finalResultSpected: new FormControl<string>('', { validators: [Validators.required, noWhitespaceValidator()], nonNullable: true }),
      initPaymentTime: new FormControl<number>(100, { validators: [Validators.required, Validators.min(100), Validators.max(10000), notDecimalValidator()], nonNullable: true }),
      debitPaymentTime: new FormControl<number>(500, { validators: [Validators.required, Validators.min(100), Validators.max(10000), notDecimalValidator()], nonNullable: true }),
      creditPaymentTime: new FormControl<number>(200, { validators: [Validators.required, Validators.min(100), Validators.max(10000), notDecimalValidator()], nonNullable: true }),
      paymentResultTime: new FormControl<number>(300, { validators: [Validators.required, Validators.min(100), Validators.max(10000), notDecimalValidator()], nonNullable: true }),
    });
  }

  public goToMenu(): void {
    this.router.navigate(['']);
  }

  public executePayment(): void {
    this.paymentDetailForm.markAllAsTouched();
    if (!this.paymentDetailForm.valid) {
      return;
    }
    let paymentDetailData: PaymentDetail = new PaymentDetail(
      this.paymentDetailForm.value.creditPaymentTime!,
      this.paymentDetailForm.value.debitPaymentTime!,
      this.paymentDetailForm.value.finalResultSpected!,
      this.paymentDetailForm.value.initPaymentTime!,
      this.paymentDetailForm.value.keyValueDestination!,
      this.paymentDetailForm.value.paymentResultTime!,
      this.paymentDetailForm.value.phoneNumberOrigin!,
      this.paymentDetailForm.value.value!
    );
    console.log('Execute payment with data: ', paymentDetailData);
    this.paymentDetailEmitted.emit(paymentDetailData);
  }

}
