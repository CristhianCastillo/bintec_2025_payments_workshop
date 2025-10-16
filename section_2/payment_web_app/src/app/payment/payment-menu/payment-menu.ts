import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-payment-menu',
  imports: [],
  templateUrl: './payment-menu.html',
  styleUrl: './payment-menu.css'
})
export class PaymentMenu implements OnInit {

  constructor(private router: Router) { }

  ngOnInit(): void {
  }

  public goToReactivePayment(): void {
    this.router.navigate(['/payment/reactive']);
  }

  public goToReqResPayment(): void {
    this.router.navigate(['/payment/request-response']);
  }

}
