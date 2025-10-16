export class PaymentDetail {
  public creditPaymentTime: number;
  public debitPaymentTime: number;
  public finalResultSpected: string;
  public initPaymentTime: number;
  public keyValueDestination: string;
  public paymentResultTime: number;
  public phoneNumberOrigin: string;
  public value: string;

  constructor(
    creditPaymentTime: number,
    debitPaymentTime: number,
    finalResultSpected: string,
    initPaymentTime: number,
    keyValueDestination: string,
    paymentResultTime: number,
    phoneNumberOrigin: string,
    value: string
  ) {
    this.creditPaymentTime = creditPaymentTime;
    this.debitPaymentTime = debitPaymentTime;
    this.finalResultSpected = finalResultSpected;
    this.initPaymentTime = initPaymentTime;
    this.keyValueDestination = keyValueDestination;
    this.paymentResultTime = paymentResultTime;
    this.phoneNumberOrigin = phoneNumberOrigin;
    this.value = value;
  }
}
