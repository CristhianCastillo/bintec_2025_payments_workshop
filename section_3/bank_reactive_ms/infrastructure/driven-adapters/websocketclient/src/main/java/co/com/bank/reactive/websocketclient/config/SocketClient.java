package co.com.bank.reactive.websocketclient.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.reactive.socket.WebSocketMessage;
import org.springframework.web.reactive.socket.WebSocketSession;
import org.springframework.web.reactive.socket.client.WebSocketClient;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.net.URI;
import java.util.Optional;

@Slf4j
public class SocketClient {

    private Sinks.Many<String> sendBuffer;
    private Sinks.Many<String> receiveBuffer;
    private Disposable subscription;
    private WebSocketSession session;

    public void connect(WebSocketClient webSocketClient, URI uri) {
        this.sendBuffer = Sinks.many().unicast().onBackpressureBuffer();
        this.receiveBuffer = Sinks.many().unicast().onBackpressureBuffer();

        this.subscription =
                webSocketClient
                        .execute(uri, this::handleSession)
                        .then(Mono.fromRunnable(this::onClose))
                        .subscribe();

        log.info("Client connected.");
    }

    public void disconnect() {
        if (this.subscription != null && !this.subscription.isDisposed()) {
            this.subscription.dispose();
            this.subscription = null;

            onClose();
        }

        log.info("Client disconnected.");
    }

    public void send(String message) {
        this.sendBuffer.tryEmitNext(message);
    }

    public Flux<String> receive() {
        return this.receiveBuffer.asFlux();
    }

    public Optional<WebSocketSession> session() {
        return Optional.ofNullable(this.session);
    }

    private Mono<Void> handleSession(WebSocketSession session) {
        this.onOpen(session);

        Mono<Void> input = session.receive().map(WebSocketMessage::getPayloadAsText)
                .doOnNext(this.receiveBuffer::tryEmitNext)
                .then();

        Mono<Void> output = session.send(this.sendBuffer.asFlux()
                .map(session::textMessage)
        );

        return Mono.zip(input, output)
                .then();
    }

    private void onOpen(WebSocketSession session) {
        this.session = session;
        log.info("Session opened");
    }

    private void onClose() {
        this.session = null;
        log.info("Session closed");
    }
}
