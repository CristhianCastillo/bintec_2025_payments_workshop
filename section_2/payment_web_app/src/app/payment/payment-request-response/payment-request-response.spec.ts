import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PaymentRequestResponse } from './payment-request-response';

describe('PaymentRequestResponse', () => {
  let component: PaymentRequestResponse;
  let fixture: ComponentFixture<PaymentRequestResponse>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PaymentRequestResponse]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PaymentRequestResponse);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
