package co.com.bank.reactive.model.payment.gateways;

import co.com.bank.reactive.model.payment.CreditPaymentResult;
import co.com.bank.reactive.model.payment.DebitPaymentResult;
import co.com.bank.reactive.model.payment.InitPaymentResult;
import co.com.bank.reactive.model.payment.PaymentParam;
import co.com.bank.reactive.model.payment.PaymentResult;
import reactor.core.publisher.Mono;

public interface PaymentGateway {
    Mono<InitPaymentResult> initPayment(PaymentParam paymentParam);

    Mono<DebitPaymentResult> executeDebitPayment(InitPaymentResult initPaymentResult);

    Mono<CreditPaymentResult> executeCreditPayment(DebitPaymentResult debitPaymentResult);

    Mono<PaymentResult> getPaymentResult(DebitPaymentResult debitPaymentResult, CreditPaymentResult creditPaymentResult);
}
