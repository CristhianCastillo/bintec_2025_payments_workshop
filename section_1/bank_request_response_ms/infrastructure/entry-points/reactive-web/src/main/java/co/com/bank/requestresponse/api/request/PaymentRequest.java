package co.com.bank.requestresponse.api.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentRequest {

    @NotEmpty(message = "phoneNumberOrigin can not be empty")
    private String phoneNumberOrigin;

    @NotEmpty(message = "keyValueDestination can not be empty")
    private String keyValueDestination;

    @NotEmpty(message = "value can not be empty")
    private String value;

    @NotEmpty(message = "finalResultSpected can not be empty")
    private String finalResultSpected;

    private long initPaymentTime;
    private long debitPaymentTime;
    private long creditPaymentTime;
    private long paymentResultTime;
}
