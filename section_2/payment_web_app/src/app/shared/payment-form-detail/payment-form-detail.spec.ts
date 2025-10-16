import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PaymentFormDetail } from './payment-form-detail';

describe('PaymentFormDetail', () => {
  let component: PaymentFormDetail;
  let fixture: ComponentFixture<PaymentFormDetail>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PaymentFormDetail]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PaymentFormDetail);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
