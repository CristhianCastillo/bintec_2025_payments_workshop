package co.com.bank.reactive.websocketserver.handler;

import co.com.bank.reactive.model.enums.TechnicalMessage;
import co.com.bank.reactive.model.exception.TechnicalException;
import co.com.bank.reactive.model.report.Report;
import co.com.bank.reactive.websocketserver.service.WebSocketBaseService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

@Slf4j
@AllArgsConstructor
public class PaymentResultHandler implements WebSocketHandler {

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
                .doOnNext(message -> log.info("PaymentResult :: Received from connectionId=[{}]: [{}]", connectionId, message))
                .flatMap(this::processMessage)
                .then();
    }

    private Mono<Void> processMessage(String message) {
        return Mono.fromRunnable(() -> {
            try {
                Report reportMessage = this.objectMapper.readValue(message, Report.class);

                WebSocketSession targetSession = this.webSocketBaseService.getSession(reportMessage.getSessionId());
                if (targetSession != null) {
                    targetSession.send(Mono.just(targetSession.textMessage(this.getMessageToSend(reportMessage)))).subscribe();
                    log.info("PaymentResult :: Message sent to connectionId=[{}]: [{}]", reportMessage.getSessionId(), reportMessage);
                } else {
                    log.warn("PaymentResult :: Target connectionId=[{}] not found", reportMessage.getSessionId());
                }
            } catch (Exception e) {
                log.error("PaymentResult :: Error processing message: {}", e.getMessage());
            }
        });
    }

    private String getMessageToSend(Report report) {
        try {
            return this.objectMapper.writeValueAsString(report);
        } catch (JsonProcessingException e) {
            throw new TechnicalException(TechnicalMessage.INTERNAL_ERROR);
        }
    }
}
