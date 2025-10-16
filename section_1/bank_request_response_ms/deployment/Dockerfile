FROM eclipse-temurin:21-jre-alpine
VOLUME /tmp

RUN apk add curl

RUN apk add curl
RUN addgroup -S appgroup && adduser -S -G appgroup appuser && chown -R appuser:appgroup /tmp

COPY applications/app-service/build/libs/bank_request_response_ms.jar bank_request_response_ms.jar
RUN sh -c 'touch /bank_request_response_ms.jar'

ENV TZ=America/Bogota
ENV JAVA_OPTS=" -XX:+UseContainerSupport -XX:MaxRAMPercentage=70 -Djava.security.egd=file:/dev/./urandom"

USER appuser
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS  -jar bank_request_response_ms.jar" ]
