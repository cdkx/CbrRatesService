FROM maven:3.9.11-eclipse-temurin-25-alpine AS builder
WORKDIR /build
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

FROM eclipse-temurin:25-jre-alpine

RUN addgroup -S appgroup && \
    adduser -S appuser -G appgroup -h /app -s /sbin/nologin

WORKDIR /app

COPY cbr.crt /tmp/cbr.crt
RUN keytool -import -trustcacerts \
    -keystore $JAVA_HOME/lib/security/cacerts \
    -storepass changeit -noprompt \
    -alias cbr -file /tmp/cbr.crt && \
    rm -f /tmp/cbr.crt

COPY --from=builder --chown=appuser:appgroup /build/target/*.jar app.jar

RUN mkdir -p /app/tmp /app/logs /app/config && \
    chown -R appuser:appgroup /app && \
    chmod -R 755 /app

USER appuser

ENV JAVA_OPTS="-XX:MaxRAMPercentage=75.0 \
    -Djava.security.egd=file:/dev/./urandom \
    -Djava.io.tmpdir=/app/tmp \
    -Dlogging.file.path=/app/logs"

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
    CMD wget -qO- http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]