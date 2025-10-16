package co.com.bank.requestresponse.h2db.adapter;

import co.com.bank.requestresponse.h2db.mapper.PaymentMapper;
import co.com.bank.requestresponse.h2db.repository.PaymentTransactionRepository;
import co.com.bank.requestresponse.model.report.ReportTransaction;
import co.com.bank.requestresponse.model.report.gateways.ReportTransactionGateway;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@AllArgsConstructor
@Slf4j
@Service
public class ReportTransactionAdapter implements ReportTransactionGateway {

    private final PaymentTransactionRepository repository;

    @Override
    public Mono<ReportTransaction> save(ReportTransaction reportTransaction) {
        return this.repository.save(PaymentMapper.MAPPER.modelParamToEntity(reportTransaction))
                .doOnNext(entity -> log.info("Report saved with id: {}", entity.getId()))
                .map(result -> PaymentMapper.MAPPER.entityToModel(result));
    }

    @Override
    public Mono<ReportTransaction> update(ReportTransaction reportTransaction) {
        return this.repository.save(PaymentMapper.MAPPER.modelParamUpdateToEntity(reportTransaction))
                .doOnNext(entity -> log.info("Report updated with id: {}", entity.getId()))
                .map(result -> PaymentMapper.MAPPER.entityToModel(result));
    }

    @Override
    public Mono<ReportTransaction> getById(Long id) {
        return this.repository.findById(id)
                .doOnNext(entity -> log.info("Report found with id: {}", entity.getId()))
                .map(PaymentMapper.MAPPER::entityToModel);
    }
}
