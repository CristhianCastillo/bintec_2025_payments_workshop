package co.com.bank.reactive.model.exception;

import co.com.bank.reactive.model.enums.TechnicalMessage;
import lombok.Getter;

@Getter
public class TechnicalException extends BankException {

    public TechnicalException(TechnicalMessage technicalMessage) {
        super(technicalMessage);
    }

    public TechnicalException(Throwable cause, TechnicalMessage technicalMessage) {
        super(cause, technicalMessage);
    }

    public TechnicalException(String message, TechnicalMessage technicalMessage) {
        super(message, technicalMessage);
    }
}