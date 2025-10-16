package co.com.bank.reactive.websocketserver.handler;

import co.com.bank.reactive.websocketserver.service.WebSocketBaseService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

@Slf4j
@AllArgsConstructor
public class ChatHandler implements WebSocketHandler {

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
                .doOnNext(message -> log.info("Chat :: Received from connectionId=[{}]: [{}]", connectionId, message))
                .flatMap(this::processMessage)
                .then();
    }

    private Mono<Void> processMessage(String message) {
        return Mono.fromRunnable(() -> {
            try {
                JsonNode jsonNode = objectMapper.readTree(message);
                String targetConnectionId = jsonNode.get("targetConnectionId").asText();
                String messageContent = jsonNode.get("message").asText();

                WebSocketSession targetSession = this.webSocketBaseService.getSession(targetConnectionId);
                if (targetSession != null) {
                    targetSession.send(Mono.just(targetSession.textMessage(messageContent))).subscribe();
                    log.info("Chat :: Message sent to connectionId=[{}]: [{}]", targetConnectionId, messageContent);
                } else {
                    log.warn("Chat :: Target connectionId=[{}] not found", targetConnectionId);
                }
            } catch (Exception e) {
                log.error("Chat :: Error processing message: {}", e.getMessage());
            }
        });
    }
}
