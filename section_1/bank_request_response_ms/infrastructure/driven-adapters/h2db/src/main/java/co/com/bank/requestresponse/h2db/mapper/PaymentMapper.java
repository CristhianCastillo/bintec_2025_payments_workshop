package co.com.bank.requestresponse.h2db.mapper;

import co.com.bank.requestresponse.h2db.entity.PaymentTransactionEntity;
import co.com.bank.requestresponse.model.report.ReportTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PaymentMapper {

    PaymentMapper MAPPER = Mappers.getMapper(PaymentMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "reportPercentage", source = "reportTransactionParam.reportPercentage")
    @Mapping(target = "message", source = "reportTransactionParam.message")
    @Mapping(target = "creditPaymentId", source = "reportTransactionParam.paymentResult.creditPaymentId")
    @Mapping(target = "debitPaymentId", source = "reportTransactionParam.paymentResult.debitPaymentId")
    @Mapping(target = "value", source = "reportTransactionParam.paymentResult.value")
    @Mapping(target = "clientOrigin", source = "reportTransactionParam.paymentResult.clientOrigin")
    @Mapping(target = "clientDestination", source = "reportTransactionParam.paymentResult.clientDestination")
    @Mapping(target = "keyValueDestination", source = "reportTransactionParam.paymentResult.keyValueDestination")
    @Mapping(target = "resultTransaction", source = "reportTransactionParam.paymentResult.result")
    PaymentTransactionEntity modelParamToEntity(ReportTransaction reportTransactionParam);

    @Mapping(target = "id", source = "reportTransactionParam.sessionId")
    @Mapping(target = "reportPercentage", source = "reportTransactionParam.reportPercentage")
    @Mapping(target = "message", source = "reportTransactionParam.message")
    @Mapping(target = "creditPaymentId", source = "reportTransactionParam.paymentResult.creditPaymentId")
    @Mapping(target = "debitPaymentId", source = "reportTransactionParam.paymentResult.debitPaymentId")
    @Mapping(target = "value", source = "reportTransactionParam.paymentResult.value")
    @Mapping(target = "clientOrigin", source = "reportTransactionParam.paymentResult.clientOrigin")
    @Mapping(target = "clientDestination", source = "reportTransactionParam.paymentResult.clientDestination")
    @Mapping(target = "keyValueDestination", source = "reportTransactionParam.paymentResult.keyValueDestination")
    @Mapping(target = "resultTransaction", source = "reportTransactionParam.paymentResult.result")
    PaymentTransactionEntity modelParamUpdateToEntity(ReportTransaction reportTransactionParam);

    @Mapping(target = "sessionId", source = "id")
    @Mapping(target = "reportPercentage", source = "reportPercentage")
    @Mapping(target = "message", source = "message")
    @Mapping(target = "paymentResult.creditPaymentId", source = "creditPaymentId")
    @Mapping(target = "paymentResult.debitPaymentId", source = "debitPaymentId")
    @Mapping(target = "paymentResult.value", source = "value")
    @Mapping(target = "paymentResult.clientOrigin", source = "clientOrigin")
    @Mapping(target = "paymentResult.clientDestination", source = "clientDestination")
    @Mapping(target = "paymentResult.keyValueDestination", source = "keyValueDestination")
    @Mapping(target = "paymentResult.result", source = "resultTransaction")
    ReportTransaction entityToModel(PaymentTransactionEntity paymentEntity);
}
