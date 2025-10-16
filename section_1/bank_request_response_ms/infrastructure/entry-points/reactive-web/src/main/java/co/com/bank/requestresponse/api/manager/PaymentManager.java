package co.com.bank.requestresponse.api.manager;

import co.com.bank.requestresponse.api.mapper.ReportApiMapper;
import co.com.bank.requestresponse.api.request.PaymentRequest;
import co.com.bank.requestresponse.api.response.dto.InitPaymentResultDto;
import co.com.bank.requestresponse.api.response.dto.ReportPaymentDto;
import co.com.bank.requestresponse.usecase.PaymentUseCase;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
@Slf4j
public class PaymentManager {

    private final PaymentUseCase paymentUseCase;

    public Mono<InitPaymentResultDto> initPayment(PaymentRequest paymentRequest) {
        return this.paymentUseCase.executeInitPayment(ReportApiMapper.MAPPER.paymentRequestToModel(paymentRequest))
                .doOnSuccess(initPaymentResult -> this.paymentUseCase.executePayment(initPaymentResult).subscribe())
                .map(ReportApiMapper.MAPPER::initPaymentModelToDto);
    }

    public Mono<ReportPaymentDto> getReportPayment(Long id) {
        return this.paymentUseCase.getReportById(id)
                .map(ReportApiMapper.MAPPER::reportModelToPaymentResponse);
    }
}
