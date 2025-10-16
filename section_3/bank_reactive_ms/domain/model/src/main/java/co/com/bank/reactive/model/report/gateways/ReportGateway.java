package co.com.bank.reactive.model.report.gateways;

import co.com.bank.reactive.model.report.Report;
import reactor.core.publisher.Mono;

public interface ReportGateway {
    Mono<Void> reportStatus(Report report);
}
