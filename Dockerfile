FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /app
COPY . .
RUN chmod +x ./gradlew
RUN ./gradlew installDist

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/build/install/homework5 /app

ENV LANG=C.UTF-8
ENV LC_ALL=C.UTF-8

CMD ["./bin/homework5"]