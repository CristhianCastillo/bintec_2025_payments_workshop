import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PaymentMenu } from './payment-menu';

describe('PaymentMenu', () => {
  let component: PaymentMenu;
  let fixture: ComponentFixture<PaymentMenu>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PaymentMenu]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PaymentMenu);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
