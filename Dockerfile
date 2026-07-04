FROM eclipse-temurin:17-jdk-alpine

WORKDIR /data

COPY target/dsbd-hello-0.0.1-SNAPSHOT.jar /data/dsbd-hello-SNAPSHOT.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "/data/dsbd-hello-SNAPSHOT.jar"]
