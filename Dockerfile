# Dockerfile
FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app
COPY . .
RUN ./gradlew installDist

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app
COPY --from=builder /app/build/install/homework5 /app

CMD ["./bin/homework5"]