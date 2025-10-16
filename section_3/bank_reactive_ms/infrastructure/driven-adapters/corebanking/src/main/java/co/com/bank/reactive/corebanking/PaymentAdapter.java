package co.com.bank.reactive.corebanking;

import co.com.bank.reactive.model.enums.TechnicalMessage;
import co.com.bank.reactive.model.exception.BusinessException;
import co.com.bank.reactive.model.exception.TechnicalException;
import co.com.bank.reactive.model.payment.CreditPaymentResult;
import co.com.bank.reactive.model.payment.DebitPaymentResult;
import co.com.bank.reactive.model.payment.InitPaymentResult;
import co.com.bank.reactive.model.payment.PaymentParam;
import co.com.bank.reactive.model.payment.PaymentResult;
import co.com.bank.reactive.model.payment.gateways.PaymentGateway;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.UUID;

@Slf4j
@Service
public class PaymentAdapter implements PaymentGateway {

    @Override
    public Mono<InitPaymentResult> initPayment(PaymentParam paymentParam) {
        return Mono.delay(Duration.ofMillis(paymentParam.getInitPaymentTime()))
                .thenReturn(InitPaymentResult.builder()
                        .result("OK")
                        .value(paymentParam.getValue())
                        .clientOrigin("Some Client Origin")
                        .clientDestination("Some Client Destination")
                        .paymentParam(paymentParam)
                        .build());
    }

    @Override
    public Mono<DebitPaymentResult> executeDebitPayment(InitPaymentResult initPaymentResult) {
        return Mono.defer(() -> {
            if (initPaymentResult.getPaymentParam().getFinalResultSpected().equals("BUSINESS_ERROR")) {
                return Mono.error(new BusinessException("Cuenta Debito bloqueada!", TechnicalMessage.BUSINESS_ERROR));
            }
            return Mono.delay(Duration.ofMillis(initPaymentResult.getPaymentParam().getDebitPaymentTime()))
                    .thenReturn(DebitPaymentResult.builder()
                            .initPaymentResult(initPaymentResult)
                            .result("OK")
                            .debitPaymentId(this.generateTransactionId())
                            .value(initPaymentResult.getValue())
                            .build());
        });
    }

    @Override
    public Mono<CreditPaymentResult> executeCreditPayment(DebitPaymentResult debitPaymentResult) {
        return Mono.defer(() -> {
            if (debitPaymentResult.getInitPaymentResult().getPaymentParam().getFinalResultSpected().equals("TECHNICAL_ERROR")) {
                return Mono.error(new TechnicalException("Error desconocido al efectuar el Credito", TechnicalMessage.INTERNAL_ERROR));
            }
            return Mono.delay(Duration.ofMillis(debitPaymentResult.getInitPaymentResult().getPaymentParam().getCreditPaymentTime()))
                    .thenReturn(CreditPaymentResult.builder()
                            .initPaymentResult(debitPaymentResult.getInitPaymentResult())
                            .result("OK")
                            .creditPaymentId(this.generateTransactionId())
                            .value(debitPaymentResult.getValue())
                            .build());
        });
    }

    @Override
    public Mono<PaymentResult> getPaymentResult(DebitPaymentResult debitPaymentResult, CreditPaymentResult creditPaymentResult) {
        return Mono.delay(Duration.ofMillis(debitPaymentResult.getInitPaymentResult().getPaymentParam().getPaymentResultTime()))
                .thenReturn(PaymentResult.builder()
                        .result("OK")
                        .creditPaymentId(creditPaymentResult.getCreditPaymentId())
                        .debitPaymentId(debitPaymentResult.getDebitPaymentId())
                        .value(creditPaymentResult.getValue())
                        .clientOrigin(debitPaymentResult.getInitPaymentResult().getClientOrigin())
                        .clientDestination(creditPaymentResult.getInitPaymentResult().getClientDestination())
                        .keyValueDestination(debitPaymentResult.getInitPaymentResult().getPaymentParam().getKeyValueDestination())
                        .build());
    }

    private String generateTransactionId() {
        return UUID.randomUUID().toString();
    }
}
