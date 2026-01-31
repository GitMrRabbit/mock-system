FROM openjdk:11-jre-slim
WORKDIR /app
COPY target/mock-web-interface-1.0.0.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]