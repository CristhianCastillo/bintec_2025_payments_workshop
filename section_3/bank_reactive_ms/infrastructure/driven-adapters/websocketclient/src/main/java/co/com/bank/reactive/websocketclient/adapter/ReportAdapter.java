package co.com.bank.reactive.websocketclient.adapter;

import co.com.bank.reactive.model.enums.TechnicalMessage;
import co.com.bank.reactive.model.exception.TechnicalException;
import co.com.bank.reactive.model.report.Report;
import co.com.bank.reactive.model.report.gateways.ReportGateway;
import co.com.bank.reactive.websocketclient.config.SocketWebClientConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.socket.client.WebSocketClient;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

@Slf4j
@RequiredArgsConstructor
@Service
public class ReportAdapter implements ReportGateway {

    private final WebSocketClient webSocketClient;
    private final SocketWebClientConfig socketWebClientConfig;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> reportStatus(Report report) {
        return Mono.delay(Duration.ofMillis(200))
                .then(Mono.defer(() -> this.webSocketClient.execute(this.getURI(), session ->
                        session.send(Mono.just(session.textMessage(this.getMessageToSend(report))))
                                .then(session.close())))
                );
    }

    private URI getURI() {
        try {
            return new URI(this.socketWebClientConfig.getUrl() + this.socketWebClientConfig.getPort() + this.socketWebClientConfig.getPaymentResultPath());
        } catch (URISyntaxException error) {
            throw new IllegalArgumentException(error);
        }
    }

    private String getMessageToSend(Report report) {
        try {
            return this.objectMapper.writeValueAsString(report);
        } catch (JsonProcessingException e) {
            throw new TechnicalException(TechnicalMessage.INTERNAL_ERROR);
        }
    }
}
