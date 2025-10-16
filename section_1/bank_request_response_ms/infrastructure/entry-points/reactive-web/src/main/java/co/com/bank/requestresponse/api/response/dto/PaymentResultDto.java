package co.com.bank.requestresponse.api.response.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentResultDto {
    private String result;
    private String creditPaymentId;
    private String debitPaymentId;
    private String value;
    private String clientOrigin;
    private String clientDestination;
    private String keyValueDestination;
}
