package co.com.bank.requestresponse.model.payment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class DebitPaymentResult {
    InitPaymentResult initPaymentResult;
    String result;
    String debitPaymentId;
    String value;
}
