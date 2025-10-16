import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LoadingPayment } from './loading-payment';

describe('LoadingPayment', () => {
  let component: LoadingPayment;
  let fixture: ComponentFixture<LoadingPayment>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LoadingPayment]
    })
    .compileComponents();

    fixture = TestBed.createComponent(LoadingPayment);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
