package co.com.bank.requestresponse.model.report.gateways;

import co.com.bank.requestresponse.model.report.ReportTransaction;
import reactor.core.publisher.Mono;

public interface ReportTransactionGateway {
    Mono<ReportTransaction> save(ReportTransaction reportTransaction);

    Mono<ReportTransaction> getById(Long id);

    Mono<ReportTransaction> update(ReportTransaction reportTransaction);
}
