import { Component, inject, OnDestroy, OnInit } from '@angular/core';
import { PaymentFormDetail } from '../../shared/payment-form-detail/payment-form-detail';
import { PaymentDetail } from '../../core/models/payment-detail.model';
import { WebsocketService } from '../../core/services/websocket/websocket.service';
import { Subscription } from 'rxjs';
import { NgbModal, NgbModalRef } from '@ng-bootstrap/ng-bootstrap';
import { LoadingPayment } from '../../shared/loading-payment/loading-payment';
import { PaymentReport } from '../../core/models/payment-report.model';
import { Router } from '@angular/router';

@Component({
  selector: 'app-payment-reactive',
  imports: [PaymentFormDetail],
  templateUrl: './payment-reactive.html',
  styleUrl: './payment-reactive.css',
  providers: [WebsocketService]
})
export class PaymentReactive implements OnInit, OnDestroy {

  private messageSubscription: Subscription = null as any;
  private modalService = inject(NgbModal);
  private loadingPaymentModal: NgbModalRef = null as any;

  constructor(private webSocketService: WebsocketService, private router: Router) { }

  public ngOnInit(): void {
    this.messageSubscription = this.webSocketService.getMessages()
      .subscribe({
        next: (message) => {
          const paymentReport: PaymentReport = message as PaymentReport;
          console.log('Received message from server: ', paymentReport);
          console.log(this.loadingPaymentModal)
          if (this.loadingPaymentModal) {
            console.log('Updating loading modal message: ', paymentReport.message);
            this.loadingPaymentModal.componentInstance.updatePaymentResult(paymentReport);
          }
        },
        // complete: () => {
        //   console.log('WebSocket connection closed');
        // },
        error: (err) => {
          console.error('WebSocket error: ', err);
        }
      });
  }

  public ngOnDestroy(): void {
    console.log('PaymentReactive - ngOnDestroy - Closing WebSocket connection');
    this.messageSubscription.unsubscribe();
    this.webSocketService.closeConnection();
  }

  public handlerPaymentRequest(event: PaymentDetail): void {
    console.log('PaymentReactive - handlerPaymentRequest - event: ', event);
    this.loadingPaymentModal = this.modalService.open(LoadingPayment, { centered: true, backdrop: 'static' });
    this.loadingPaymentModal.componentInstance.closeModalEmitted.subscribe(
      () => { this.router.navigate(['']); }
    )
    this.webSocketService.sendMessage(event);
  }

}
