FROM eclipse-temurin:21-jre

LABEL authors="Juan Manuel"

WORKDIR /app

COPY build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]