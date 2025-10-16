package co.com.bank.reactive.model.payment;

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
public class PaymentParam {
    String sessionId;
    String phoneNumberOrigin;
    String keyValueDestination;
    String value;
    String finalResultSpected; // OK, TECHNICAL_ERROR, BUSINESS_ERROR

    long initPaymentTime;
    long debitPaymentTime;
    long creditPaymentTime;
    long paymentResultTime;
}
