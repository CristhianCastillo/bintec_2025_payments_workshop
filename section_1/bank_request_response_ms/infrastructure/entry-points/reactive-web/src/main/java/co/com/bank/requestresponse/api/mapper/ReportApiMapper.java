package co.com.bank.requestresponse.api.mapper;

import co.com.bank.requestresponse.api.request.PaymentRequest;
import co.com.bank.requestresponse.api.response.dto.InitPaymentResultDto;
import co.com.bank.requestresponse.api.response.dto.ReportPaymentDto;
import co.com.bank.requestresponse.model.payment.InitPaymentResult;
import co.com.bank.requestresponse.model.payment.PaymentParam;
import co.com.bank.requestresponse.model.report.ReportTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ReportApiMapper {

    ReportApiMapper MAPPER = Mappers.getMapper(ReportApiMapper.class);

    PaymentParam paymentRequestToModel(PaymentRequest paymentRequestRequest);

    ReportPaymentDto reportModelToPaymentResponse(ReportTransaction reportTransaction);

    InitPaymentResultDto initPaymentModelToDto(InitPaymentResult initPaymentResult);
}
