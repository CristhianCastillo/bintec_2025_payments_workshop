package co.com.bank.reactive.websocketserver.handler;

import co.com.bank.reactive.model.payment.PaymentParam;
import co.com.bank.reactive.usecase.payment.PaymentUseCase;
import co.com.bank.reactive.websocketserver.service.WebSocketBaseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

@Slf4j
@AllArgsConstructor
public class PaymentInitHandler implements WebSocketHandler {

    private final PaymentUseCase paymentUseCase;
    private final ObjectMapper objectMapper;
    private final WebSocketBaseService webSocketBaseService;

    @Override
    public Mono<Void> handle(WebSocketSession session) {
        String connectionId = this.webSocketBaseService.getConnectionId(session);
        return this.webSocketBaseService.onConnectionEstablished(session, connectionId)
                .then(this.doLogic(session, connectionId))
                .doOnError(error -> this.webSocketBaseService.onTransportError(session, error))
                .doFinally(signalType -> this.webSocketBaseService.onConnectionClosed(session, signalType));
    }

    public Mono<Void> doLogic(WebSocketSession session, String connectionId) {
        return session
                .receive()
                .map(WebSocketMessage::getPayloadAsText)
                .doOnNext(message -> log.info("PaymentInit :: Received from connectionId=[{}]: [{}]", connectionId, message))
                .flatMap(payload -> this.processMessage(connectionId, payload))
                .then();
    }

    private Mono<Void> processMessage(String connectionId, String message) {
        return Mono.fromRunnable(() -> {
            try {
                PaymentParam paymentParam = this.objectMapper.readValue(message, PaymentParam.class);
                paymentParam.setSessionId(connectionId);
                this.paymentUseCase.executePayment(paymentParam)
                        .subscribe();
            } catch (Exception e) {
                log.error("PaymentInit :: Error processing message: {}", e.getMessage());
            }
        });
    }
}
