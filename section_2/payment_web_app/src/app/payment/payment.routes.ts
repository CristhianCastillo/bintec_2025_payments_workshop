import { Routes } from '@angular/router';

export const PAYMENT_ROUTES: Routes = [
  { path: '', redirectTo: 'menu', pathMatch: 'full' },
  { path: 'menu', loadComponent: () => import('./payment-menu/payment-menu').then(m => m.PaymentMenu) },
  { path: 'reactive', loadComponent: () => import('./payment-reactive/payment-reactive').then(m => m.PaymentReactive) },
  { path: 'request-response', loadComponent: () => import('./payment-request-response/payment-request-response').then(m => m.PaymentRequestResponse) }
];
