package co.com.bank.requestresponse.h2db.repository;

import co.com.bank.requestresponse.h2db.entity.PaymentTransactionEntity;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

public interface PaymentTransactionRepository extends ReactiveCrudRepository<PaymentTransactionEntity, Long> {
    @Modifying
    @Transactional
    @Query("UPDATE payment_transaction SET message = :newMessage, report_percentage = :newPercentage WHERE id = :transactionId")
    Mono<Integer> updateAfterCommit(Long transactionId, String newMessage, int newPercentage);
}
