# --- Builder Stage ---
FROM eclipse-temurin:17-jdk AS builder
WORKDIR /app

COPY . .
RUN ./gradlew clean bootJar -x test

# --- Runtime Stage ---
FROM eclipse-temurin:17-jre
WORKDIR /app

COPY --from=builder /app/build/libs/*.jar asset-service.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "asset-service.jar"]
