FROM eclipse-temurin:17-jdk-jammy

COPY target/mobile-0.0.1-SNAPSHOT.jar mobile.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/mobile.jar"]