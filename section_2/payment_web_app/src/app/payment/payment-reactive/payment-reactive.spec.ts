import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PaymentReactive } from './payment-reactive';

describe('PaymentReactive', () => {
  let component: PaymentReactive;
  let fixture: ComponentFixture<PaymentReactive>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PaymentReactive]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PaymentReactive);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
