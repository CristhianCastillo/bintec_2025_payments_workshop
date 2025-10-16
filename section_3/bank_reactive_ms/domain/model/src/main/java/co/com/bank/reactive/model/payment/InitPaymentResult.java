package co.com.bank.reactive.model.payment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class InitPaymentResult {
    PaymentParam paymentParam;
    String result;
    String value;
    String clientOrigin;
    String clientDestination;
}
