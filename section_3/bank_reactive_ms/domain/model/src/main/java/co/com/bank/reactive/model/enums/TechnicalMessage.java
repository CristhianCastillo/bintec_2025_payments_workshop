package co.com.bank.reactive.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TechnicalMessage {

    INTERNAL_ERROR("BANK_500", "500", "We couldn't do this! Try again"),
    BUSINESS_ERROR("BANK_400", "400", "Bad request");

    private final String code;
    private final String externalCode;
    private final String message;
}
