package co.com.bank.reactive.websocketserver.config;

import co.com.bank.reactive.usecase.payment.PaymentUseCase;
import co.com.bank.reactive.websocketserver.handler.ChatHandler;
import co.com.bank.reactive.websocketserver.handler.PaymentInitHandler;
import co.com.bank.reactive.websocketserver.handler.PaymentResultHandler;
import co.com.bank.reactive.websocketserver.service.WebSocketBaseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.HandlerMapping;
import org.springframework.web.reactive.handler.SimpleUrlHandlerMapping;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.server.support.WebSocketHandlerAdapter;

import java.util.HashMap;
import java.util.Map;

@Configuration
@AllArgsConstructor
public class SocketServerHandlerConfig {

    private final SocketWebServerConfig socketWebServerConfig;

    @Bean
    public ChatHandler chatHandler(ObjectMapper objectMapper, WebSocketBaseService webSocketBaseService) {
        return new ChatHandler(objectMapper, webSocketBaseService);
    }

    @Bean
    public PaymentInitHandler paymentInitHandler(PaymentUseCase paymentUseCase, ObjectMapper objectMapper, WebSocketBaseService webSocketBaseService) {
        return new PaymentInitHandler(paymentUseCase, objectMapper, webSocketBaseService);
    }

    @Bean
    public PaymentResultHandler paymentResultHandler(ObjectMapper objectMapper, WebSocketBaseService webSocketBaseService) {
        return new PaymentResultHandler(objectMapper, webSocketBaseService);
    }

    @Bean
    public HandlerMapping handlerMapping(ChatHandler chatHandler, PaymentInitHandler paymentInitHandler, PaymentResultHandler paymentResultHandler) {
        Map<String, WebSocketHandler> handlerByPathMap = new HashMap<>();
        handlerByPathMap.put(this.socketWebServerConfig.getChatPath(), chatHandler);
        handlerByPathMap.put(this.socketWebServerConfig.getPaymentInitPath(), paymentInitHandler);
        handlerByPathMap.put(this.socketWebServerConfig.getPaymentResultPath(), paymentResultHandler);

        SimpleUrlHandlerMapping handlerMapping = new SimpleUrlHandlerMapping();
        handlerMapping.setUrlMap(handlerByPathMap);
        handlerMapping.setOrder(-1);

        return handlerMapping;
    }

    @Bean
    public WebSocketHandlerAdapter handlerAdapter() {
        return new WebSocketHandlerAdapter();
    }
}
