package co.com.bank.requestresponse.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TechnicalMessage {

    INTERNAL_ERROR("BANK_500", "500", "We couldn't do this! Try again"),
    BUSINESS_ERROR("BANK_400", "400", "Bad request"),
    TRANSACTION_NOT_EXISTS_ERROR("BANK_404", "404", "The transaction does not exist"),
    INVALID_REQUEST_DATA("BANK_002", "400", "Parameters from request not valid"),;

    private final String code;
    private final String externalCode;
    private final String message;
}
