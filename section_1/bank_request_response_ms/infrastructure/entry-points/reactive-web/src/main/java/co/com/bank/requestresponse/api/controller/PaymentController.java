package co.com.bank.requestresponse.api.controller;

import co.com.bank.requestresponse.api.constants.TracingConstants;
import co.com.bank.requestresponse.api.manager.PaymentManager;
import co.com.bank.requestresponse.api.request.PaymentRequest;
import co.com.bank.requestresponse.api.response.dto.InitPaymentResultDto;
import co.com.bank.requestresponse.api.response.dto.ReportPaymentDto;
import co.com.bank.requestresponse.api.response.generic.GenericResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;

import static net.logstash.logback.argument.StructuredArguments.kv;

@RestController
@RequestMapping(value = "/api/v1", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
@Validated
@Slf4j
public class PaymentController {
    private final PaymentManager paymentManager;

    @PostMapping("/init-payment")
    public Mono<ResponseEntity<GenericResponse<InitPaymentResultDto>>> initPayment(@Valid @RequestBody PaymentRequest paymentRequest,
                                                                                   ServerHttpRequest request) {
        return this.paymentManager.initPayment(paymentRequest)
                .doOnSubscribe(sb -> MDC.put(TracingConstants.CLIENT_ORIGIN_PAYMENT, String.valueOf(paymentRequest.getPhoneNumberOrigin())))
                .doOnSubscribe(subscription -> log.info("Init Payment :: Request", kv("initPaymentRequest", paymentRequest)))
                .doOnSuccess(response -> log.info("Init Payment :: Response", kv("initPaymentResponse", response)))
                .doOnError(error -> log.error("Init Payment :: Response Error", kv("initPaymentError", error)))
                .map(result -> new ResponseEntity<>(GenericResponse.success(result), HttpStatus.ACCEPTED))
                .contextWrite(Context.of(TracingConstants.CLIENT_ORIGIN_PAYMENT, String.valueOf(paymentRequest.getPhoneNumberOrigin())));
    }

    @GetMapping("/payment-status/{id}")
    public Mono<ResponseEntity<GenericResponse<ReportPaymentDto>>> getPaymentStatus(@PathVariable("id") long id, ServerHttpRequest request) {
        return this.paymentManager.getReportPayment(id)
                .doOnSubscribe(subscription -> log.info("Get PaymentStatus By Id :: Request with ID: {}", id))
                .doOnSuccess(response -> log.info("Get PaymentStatus By Id :: Response", kv("paymentStatusResponse", response)))
                .doOnError(error -> log.error("Get PaymentStatus By Id :: Response Error", kv("paymentStatusError", error)))
                .map(clients -> new ResponseEntity<>(GenericResponse.success(clients), HttpStatus.OK));
    }
}
