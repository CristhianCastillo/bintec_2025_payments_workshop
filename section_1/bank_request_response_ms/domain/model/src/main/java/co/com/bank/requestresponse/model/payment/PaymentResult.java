package co.com.bank.requestresponse.model.payment;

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
public class PaymentResult {
    String result;
    String creditPaymentId;
    String debitPaymentId;
    String value;
    String clientOrigin;
    String clientDestination;
    String keyValueDestination;
}
