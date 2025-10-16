package co.com.bank.reactive.websocketserver.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class WebSocketBaseService {

    private final ConcurrentHashMap<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    public String getConnectionId(WebSocketSession session) {
        // Get value from header
        //return session.getHandshakeInfo().getHeaders().getFirst("connectionId");
        return session.getId();
    }

    public WebSocketSession getSession(String sessionId) {
        return this.sessions.get(sessionId);
    }

    public Mono<Void> onConnectionEstablished(WebSocketSession session, String connectionId) {
        return Mono.fromRunnable(() -> {
            sessions.put(connectionId, session);
            log.info("WebSocket Base connection established for sessionId=[{}]", session.getId());
        });
    }

    public void onConnectionClosed(WebSocketSession session, reactor.core.publisher.SignalType signalType) {
        String connectionId = getConnectionId(session);
        sessions.remove(connectionId);
        log.info("WebSocket Base connection closed for connectionId=[{}], reason=[{}]", connectionId, signalType);
    }

    public void onTransportError(WebSocketSession session, Throwable error) {
        String connectionId = getConnectionId(session);
        log.error("WebSocket Base transport error for connectionId=[{}]: {}", connectionId, error.getMessage(), error);
    }
}
