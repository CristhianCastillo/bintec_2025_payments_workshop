import { ChangeDetectorRef, Component, Input, output } from '@angular/core';
import { NgbActiveModal, NgbProgressbarConfig, NgbProgressbarModule } from '@ng-bootstrap/ng-bootstrap';
import { PaymentReport } from '../../core/models/payment-report.model';

@Component({
  selector: 'app-loading-payment',
  imports: [NgbProgressbarModule],
  templateUrl: './loading-payment.html',
  styleUrl: './loading-payment.css'
})
export class LoadingPayment {

  @Input() paymentResult: PaymentReport = null as any;
  public closeModalEmitted = output<boolean>();

  constructor(
    public activeModal: NgbActiveModal,
    private cdr: ChangeDetectorRef,
    private progressbarConfig: NgbProgressbarConfig
  ) {
    progressbarConfig.max = 100;
    progressbarConfig.showValue = true;
  }

  public updatePaymentResult(newPaymentResult: PaymentReport): void {
    this.paymentResult = newPaymentResult;
    this.cdr.detectChanges();
  }

  public getTypeOfProgressBar(paymentResultParam: PaymentReport): string {
    if (paymentResultParam.reportPercentage < 100) {
      return 'primary'
    }
    if (paymentResultParam.reportPercentage === 100 && paymentResultParam.message.includes('Error')) {
      return 'danger'
    }
    if (paymentResultParam.reportPercentage === 100 && paymentResultParam.paymentResult && paymentResultParam.paymentResult.result === 'OK') {
      return 'success'
    }
    return 'primary'
  }

  public onCloseModal(): void {
    this.closeModalEmitted.emit(true);
    this.activeModal.close('Close click');
  }

}
