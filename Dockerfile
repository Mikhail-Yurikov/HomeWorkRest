FROM openjdk:8-jdk-alpine
RUN mkdir -p /app
COPY target/HomeWorkRest-0.0.1-SNAPSHOT.jar /app/app.jar
WORKDIR /app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]