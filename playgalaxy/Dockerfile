FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/game-service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8082
EXPOSE 9090

ENTRYPOINT ["java", "-jar", "app.jar"]