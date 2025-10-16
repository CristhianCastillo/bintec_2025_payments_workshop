package co.com.bank.reactive.model.exception;

import co.com.bank.reactive.model.enums.TechnicalMessage;
import lombok.Getter;

@Getter
public class BusinessException extends BankException {

    public BusinessException(TechnicalMessage technicalMessage) {
        super(technicalMessage);
    }

    public BusinessException(String message, TechnicalMessage technicalMessage) {
        super(message, technicalMessage);
    }
}