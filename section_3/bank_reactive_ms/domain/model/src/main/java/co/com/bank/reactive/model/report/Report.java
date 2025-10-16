package co.com.bank.reactive.model.report;

import co.com.bank.reactive.model.payment.PaymentResult;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Report {
    String sessionId;
    int reportPercentage;
    String message;
    PaymentResult paymentResult;
}
