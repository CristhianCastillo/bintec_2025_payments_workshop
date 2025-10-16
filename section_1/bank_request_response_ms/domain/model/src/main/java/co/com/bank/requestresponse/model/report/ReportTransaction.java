package co.com.bank.requestresponse.model.report;

import co.com.bank.requestresponse.model.payment.PaymentResult;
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
public class ReportTransaction {
    Long sessionId;
    int reportPercentage;
    String message;
    PaymentResult paymentResult;
}
