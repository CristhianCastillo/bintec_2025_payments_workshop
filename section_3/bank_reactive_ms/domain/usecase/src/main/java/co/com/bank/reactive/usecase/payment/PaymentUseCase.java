package co.com.bank.reactive.usecase.payment;

import co.com.bank.reactive.model.exception.BusinessException;
import co.com.bank.reactive.model.exception.TechnicalException;
import co.com.bank.reactive.model.payment.CreditPaymentResult;
import co.com.bank.reactive.model.payment.DebitPaymentResult;
import co.com.bank.reactive.model.payment.InitPaymentResult;
import co.com.bank.reactive.model.payment.PaymentParam;
import co.com.bank.reactive.model.payment.gateways.PaymentGateway;
import co.com.bank.reactive.model.report.Report;
import co.com.bank.reactive.model.report.gateways.ReportGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class PaymentUseCase {

    private final PaymentGateway paymentGateway;
    private final ReportGateway reportGateway;

    /**
     * InitPayment
     * ExecuteDebitPayment
     * ExecuteCreditPayment
     * PaymentResult
     *
     * @param paymentParam
     * @return
     */
    public Mono<Void> executePayment(PaymentParam paymentParam) {
        return this.initPayment(paymentParam)
                .flatMap(initResult -> this.doDebitPayment(paymentParam, initResult))
                .flatMap(debitResult -> {
                            return this.doCreditPayment(debitResult)
                                    .flatMap(creditResult ->
                                            this.getPaymentResult(paymentParam, debitResult, creditResult));
                        }
                )
                .onErrorResume(BusinessException.class,
                        error -> Mono.defer(() ->
                                        this.reportGateway.reportStatus(this.generateReport(paymentParam, 100, "Error de Negocio")))
                                .then())
                .onErrorResume(TechnicalException.class,
                        error -> Mono.defer(() ->
                                        this.reportGateway.reportStatus(this.generateReport(paymentParam, 100, "Error Tecnico no conocido!")))
                                .then())
                .onErrorResume(error -> Mono.defer(() ->
                                this.reportGateway.reportStatus(this.generateReport(paymentParam, 100, "Error no conocido!")))
                        .then());
    }

    private Mono<InitPaymentResult> initPayment(PaymentParam paymentParam) {
        return this.paymentGateway.initPayment(paymentParam)
                .flatMap(initPaymentResult -> {
                    Report report = this.generateReport(paymentParam, 10, "Pago Inicializado!");
                    return this.reportGateway.reportStatus(report)
                            .thenReturn(initPaymentResult);
                });
    }

    private Mono<DebitPaymentResult> doDebitPayment(PaymentParam paymentParam, InitPaymentResult initResult) {
        return this.paymentGateway.executeDebitPayment(initResult)
                .flatMap(debitPaymentResult -> {
                    Report report = this.generateReport(paymentParam, 50, "Fondos debitados!");
                    return this.reportGateway.reportStatus(report)
                            .thenReturn(debitPaymentResult);
                });
    }

    private Mono<CreditPaymentResult> doCreditPayment(DebitPaymentResult debitPaymentResult) {
        return this.paymentGateway.executeCreditPayment(debitPaymentResult)
                .flatMap(creditPaymentResult -> {
                    Report report = this.generateReport(debitPaymentResult.getInitPaymentResult().getPaymentParam(), 90, "Fondos acreditados!");
                    return this.reportGateway.reportStatus(report)
                            .thenReturn(creditPaymentResult);
                });
    }

    private Mono<Void> getPaymentResult(PaymentParam paymentParam, DebitPaymentResult debitPaymentResult, CreditPaymentResult creditPaymentResult) {
        return this.paymentGateway.getPaymentResult(debitPaymentResult, creditPaymentResult)
                .flatMap(paymentResult -> {
                    Report report = this.generateReport(paymentParam, 100, "Pago Exitoso!");
                    report.setPaymentResult(paymentResult);
                    return this.reportGateway.reportStatus(report);
                });
    }


    private Report generateReport(PaymentParam paymentParam, int percentage, String message) {
        return Report.builder()
                .sessionId(paymentParam.getSessionId())
                .reportPercentage(percentage)
                .message(message)
                .build();
    }
}
