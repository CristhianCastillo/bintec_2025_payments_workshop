package co.com.bank.requestresponse.usecase;

import co.com.bank.requestresponse.model.enums.TechnicalMessage;
import co.com.bank.requestresponse.model.exception.BusinessException;
import co.com.bank.requestresponse.model.exception.TechnicalException;
import co.com.bank.requestresponse.model.payment.CreditPaymentResult;
import co.com.bank.requestresponse.model.payment.DebitPaymentResult;
import co.com.bank.requestresponse.model.payment.InitPaymentResult;
import co.com.bank.requestresponse.model.payment.PaymentParam;
import co.com.bank.requestresponse.model.payment.PaymentResult;
import co.com.bank.requestresponse.model.payment.gateways.PaymentGateway;
import co.com.bank.requestresponse.model.report.ReportTransaction;
import co.com.bank.requestresponse.model.report.gateways.ReportTransactionGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class PaymentUseCase {

    private final PaymentGateway paymentGateway;
    private final ReportTransactionGateway reportTransactionGateway;

    public Mono<InitPaymentResult> executeInitPayment(PaymentParam paymentParam) {
        return this.initPayment(paymentParam);
    }

    public Mono<Void> executePayment(InitPaymentResult initPaymentResult) {
        return this.doDebitPayment(initPaymentResult)
                .flatMap(debitResult -> {
                            return this.doCreditPayment(debitResult)
                                    .flatMap(creditResult ->
                                            this.getPaymentResult(debitResult, creditResult));
                        }
                )
                .onErrorResume(BusinessException.class,
                        error -> Mono.defer(() ->
                                        this.updateReportStatus(initPaymentResult.getTransactionId(), 100, "Error de Negocio"))
                                .then())
                .onErrorResume(TechnicalException.class,
                        error -> Mono.defer(() ->
                                        this.updateReportStatus(initPaymentResult.getTransactionId(), 100, "Error Tecnico no conocido!"))
                                .then())
                .onErrorResume(error -> Mono.defer(() ->
                                this.updateReportStatus(initPaymentResult.getTransactionId(), 100, "Error no conocido!"))
                        .then());
    }

    public Mono<ReportTransaction> getReportById(Long sessionId) {
        return this.reportTransactionGateway.getById(sessionId)
                .switchIfEmpty(Mono.defer(() -> Mono.error(new BusinessException(String.format("Transaction with sessionId: %s not exists", sessionId), TechnicalMessage.TRANSACTION_NOT_EXISTS_ERROR))));
    }

    private Mono<InitPaymentResult> initPayment(PaymentParam paymentParam) {
        return this.paymentGateway.initPayment(paymentParam)
                .flatMap(initPaymentResult -> {
                    ReportTransaction reportTransaction = this.generateReport(null, 10, "Pago Inicializado!");
                    reportTransaction.setPaymentResult(PaymentResult.builder()
                            .value(paymentParam.getValue())
                            .clientOrigin(initPaymentResult.getClientOrigin())
                            .clientDestination(initPaymentResult.getClientDestination())
                            .keyValueDestination(paymentParam.getKeyValueDestination())
                            .build());
                    return this.reportTransactionGateway.save(reportTransaction)
                            .map(result -> {
                                initPaymentResult.setTransactionId(result.getSessionId());
                                return initPaymentResult;
                            });
                });
    }

    private Mono<DebitPaymentResult> doDebitPayment(InitPaymentResult initResult) {
        return this.paymentGateway.executeDebitPayment(initResult)
                .flatMap(debitPaymentResult -> {
                    return this.reportTransactionGateway.getById(debitPaymentResult.getInitPaymentResult().getTransactionId())
                            .map(result -> {
                                result.setReportPercentage(50);
                                result.setMessage("Fondos debitados!");
                                result.getPaymentResult().setDebitPaymentId(debitPaymentResult.getDebitPaymentId());
                                return result;
                            })
                            .flatMap(result -> this.reportTransactionGateway.update(result))
                            .thenReturn(debitPaymentResult);
                });
    }

    private Mono<CreditPaymentResult> doCreditPayment(DebitPaymentResult debitPaymentResult) {
        return this.paymentGateway.executeCreditPayment(debitPaymentResult)
                .flatMap(creditPaymentResult -> {
                    return this.reportTransactionGateway.getById(debitPaymentResult.getInitPaymentResult().getTransactionId())
                            .map(result -> {
                                result.setReportPercentage(90);
                                result.setMessage("Fondos acreditados!");
                                result.getPaymentResult().setCreditPaymentId(creditPaymentResult.getCreditPaymentId());
                                return result;
                            })
                            .flatMap(result -> this.reportTransactionGateway.update(result))
                            .thenReturn(creditPaymentResult);
                });
    }

    private Mono<Void> getPaymentResult(DebitPaymentResult debitPaymentResult, CreditPaymentResult creditPaymentResult) {
        return this.paymentGateway.getPaymentResult(debitPaymentResult, creditPaymentResult)
                .flatMap(paymentResult -> {
                    return this.reportTransactionGateway.getById(debitPaymentResult.getInitPaymentResult().getTransactionId())
                            .map(result -> {
                                result.setReportPercentage(100);
                                result.setMessage("Pago Exitoso!");
                                result.getPaymentResult().setResult("OK");
                                return result;
                            })
                            .flatMap(result -> this.reportTransactionGateway.update(result))
                            .then();
                });
    }

    private ReportTransaction generateReport(Long transactionId, int percentage, String message) {
        return ReportTransaction.builder()
                .sessionId(transactionId)
                .reportPercentage(percentage)
                .message(message)
                .build();
    }

    private Mono<Void> updateReportStatus(Long transactionId, int percentage, String message) {
        return this.reportTransactionGateway.getById(transactionId)
                .map(result -> {
                    result.setReportPercentage(percentage);
                    result.setMessage(message);
                    return result;
                })
                .flatMap(result -> this.reportTransactionGateway.update(result))
                .then();
    }
}
