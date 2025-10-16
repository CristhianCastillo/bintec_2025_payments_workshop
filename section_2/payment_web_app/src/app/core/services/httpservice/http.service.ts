import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { PaymentDetail } from '../../models/payment-detail.model';
import { catchError, map, Observable } from 'rxjs';
import { PaymentReport } from '../../models/payment-report.model';
import { Response } from '../../models/response.model';
import { CommonConstants } from '../../constants/common-constants';
import { PaymentInitResult } from '../../models/payment-init-result.model';

@Injectable({
  providedIn: 'root'
})
export class HttpService {

  constructor(private http: HttpClient) { }

  public initPayment(request: PaymentDetail): Observable<Response<PaymentInitResult>> {
    return this.http.post<Response<PaymentInitResult>>(
      `http://localhost:8082/api/v1/init-payment`, request
    ).pipe(
      map((bodyResponse) => {
        if (bodyResponse.code === CommonConstants.SUCCESS_CODE) {
          return bodyResponse;
        } else {
          // TODO: Fix this
          console.log(bodyResponse.description);
        }
        return bodyResponse;
      }),
      catchError((err) => {
        throw err;
      })
    );
  }

  public getPaymentStatus(sessionId: number): Observable<Response<PaymentReport>> {
    return this.http.get<Response<PaymentReport>>(
      `http://localhost:8082/api/v1/payment-status/${sessionId}`
    ).pipe(
      map((bodyResponse) => {
        if (bodyResponse.code === CommonConstants.SUCCESS_CODE) {
          return bodyResponse;
        } else {
          console.log(bodyResponse.description);
        }
        return bodyResponse;
      }),
      catchError((err) => {
        throw err;
      })
    );
  }

}
