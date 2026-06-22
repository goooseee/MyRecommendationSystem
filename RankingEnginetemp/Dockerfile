# Используем легковесный образ Java 21
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Исправлено на build/libs, так как у тебя Gradle
COPY build/libs/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]