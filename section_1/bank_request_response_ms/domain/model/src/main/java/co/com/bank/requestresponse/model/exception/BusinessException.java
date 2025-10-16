package co.com.bank.requestresponse.model.exception;

import co.com.bank.requestresponse.model.enums.TechnicalMessage;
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