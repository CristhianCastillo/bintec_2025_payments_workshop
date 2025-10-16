import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    pathMatch: 'full',
    redirectTo: 'payment'
  },
  {
    path: 'payment',
    loadChildren: () => import('./payment/payment.routes').then(mod => mod.PAYMENT_ROUTES)
  },
  {
    path: 'error',
    loadComponent: () => import('./shared/error-page/error-page').then(m => m.ErrorPage),
  },
  {
    path: '**',
    pathMatch: 'full',
    loadComponent: () => import('./shared/not-found-page/not-found-page').then(m => m.NotFoundPage),
  }
];
