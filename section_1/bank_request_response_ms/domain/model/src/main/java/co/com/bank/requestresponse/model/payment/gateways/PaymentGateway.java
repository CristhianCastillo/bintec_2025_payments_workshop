package co.com.bank.requestresponse.model.payment.gateways;

import co.com.bank.requestresponse.model.payment.CreditPaymentResult;
import co.com.bank.requestresponse.model.payment.DebitPaymentResult;
import co.com.bank.requestresponse.model.payment.InitPaymentResult;
import co.com.bank.requestresponse.model.payment.PaymentParam;
import co.com.bank.requestresponse.model.payment.PaymentResult;
import reactor.core.publisher.Mono;

public interface PaymentGateway {
    Mono<InitPaymentResult> initPayment(PaymentParam paymentParam);

    Mono<DebitPaymentResult> executeDebitPayment(InitPaymentResult initPaymentResult);

    Mono<CreditPaymentResult> executeCreditPayment(DebitPaymentResult debitPaymentResult);

    Mono<PaymentResult> getPaymentResult(DebitPaymentResult debitPaymentResult, CreditPaymentResult creditPaymentResult);
}
