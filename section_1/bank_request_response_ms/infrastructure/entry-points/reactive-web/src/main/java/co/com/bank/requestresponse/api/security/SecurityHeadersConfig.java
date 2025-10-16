package co.com.bank.requestresponse.api.security;

import co.com.bank.requestresponse.api.constants.TracingConstants;
import io.micrometer.context.ContextRegistry;
import org.slf4j.MDC;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class SecurityHeadersConfig implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        HttpHeaders headers = exchange.getResponse().getHeaders();
        headers.set("Content-Security-Policy", "default-src 'self'; frame-ancestors 'self'; form-action 'self'");
        headers.set("Strict-Transport-Security", "max-age=31536000;");
        headers.set("X-Content-Type-Options", "nosniff");
        headers.set("Cache-Control", "no-store");
        headers.set("Pragma", "no-cache");
        headers.set("Referrer-Policy", "strict-origin-when-cross-origin");

        ContextRegistry.getInstance()
                .registerThreadLocalAccessor(TracingConstants.CLIENT_ORIGIN_PAYMENT, () -> MDC.get(TracingConstants.CLIENT_ORIGIN_PAYMENT),
                        clientId -> MDC.put(TracingConstants.CLIENT_ORIGIN_PAYMENT, clientId),
                        () -> MDC.remove(TracingConstants.CLIENT_ORIGIN_PAYMENT));
        return chain.filter(exchange);
    }
}
