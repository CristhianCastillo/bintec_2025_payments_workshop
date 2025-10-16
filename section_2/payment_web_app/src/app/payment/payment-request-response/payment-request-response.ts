import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { PaymentFormDetail } from '../../shared/payment-form-detail/payment-form-detail';
import { HttpService } from '../../core/services/httpservice/http.service';
import { Router } from '@angular/router';
import { PaymentDetail } from '../../core/models/payment-detail.model';
import { NgbModal, NgbModalRef } from '@ng-bootstrap/ng-bootstrap';
import { LoadingPayment } from '../../shared/loading-payment/loading-payment';
import { interval, Subscription, switchMap, take, finalize, takeWhile } from 'rxjs';
import { PaymentReport } from '../../core/models/payment-report.model';

@Component({
  selector: 'app-payment-request-response',
  imports: [PaymentFormDetail],
  templateUrl: './payment-request-response.html',
  styleUrl: './payment-request-response.css'
})
export class PaymentRequestResponse implements OnInit, OnDestroy {

  private modalService = inject(NgbModal);
  private loadingPaymentModal: NgbModalRef = null as any;
  private statusSubscription: Subscription = null as any;

  constructor(private httpService: HttpService, private router: Router) { }

  public ngOnInit(): void { }

  public ngOnDestroy(): void {
    if (this.statusSubscription) {
      this.statusSubscription.unsubscribe();
    }
  }

  public handlerPaymentRequest(event: PaymentDetail): void {
    console.log('PaymentReq/Res - handlerPaymentRequest - event: ', event);

    // Call the HTTP service to process the payment
    this.httpService.initPayment(event).subscribe({
      next: (paymentResponse) => {
        console.log('Payment initiated:', paymentResponse);
        this.loadingPaymentModal = this.modalService.open(LoadingPayment, { centered: true, backdrop: 'static' });
        this.loadingPaymentModal.componentInstance.closeModalEmitted.subscribe(
          () => { this.router.navigate(['']); }
        );
        this.startStatusPolling(paymentResponse.result.transactionId);
      },
      error: (error) => {
        console.error('Payment failed:', error);
      }
    });
  }

  private startStatusPolling(transactionId: number): void {
    this.statusSubscription = interval(2000)
      .pipe(
        take(10),
        switchMap(() => this.httpService.getPaymentStatus(transactionId)),
        takeWhile((statusResponse) => statusResponse.result.reportPercentage < 100, true),
        finalize(() => {
          console.log('Status polling completed!');
          // if (this.loadingPaymentModal) {
          //   this.loadingPaymentModal.componentInstance.updatePaymentResult('Consulta de estado finalizada');
          // }
        })
      )
      .subscribe({
        next: (statusResponse) => {
          console.log('Payment status:', statusResponse);
          if (this.loadingPaymentModal) {
            this.loadingPaymentModal.componentInstance.updatePaymentResult(statusResponse.result);
          }
        },
        error: (error) => {
          console.error('Status check failed:', error);
          // if (this.loadingPaymentModal) {
          //   this.loadingPaymentModal.componentInstance.updateMessage('Error al consultar estado');
          // }
        }
      });
  }

}
