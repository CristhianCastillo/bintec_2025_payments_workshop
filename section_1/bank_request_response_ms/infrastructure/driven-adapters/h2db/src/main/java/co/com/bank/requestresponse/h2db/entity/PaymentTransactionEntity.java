package co.com.bank.requestresponse.h2db.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("payment_transaction")
public class PaymentTransactionEntity {
    @Id
    @Column("id")
    private Long id;

    @Column("report_percentage")
    private int reportPercentage;

    @Column("message")
    private String message;

    @Column("credit_payment_id")
    private String creditPaymentId;

    @Column("debit_payment_id")
    private String debitPaymentId;

    @Column("value_payment")
    private String value;

    @Column("client_origin")
    private String clientOrigin;

    @Column("client_destination")
    private String clientDestination;

    @Column("key_value_destination")
    private String keyValueDestination;

    @Column("result_transaction")
    private String resultTransaction;
}
