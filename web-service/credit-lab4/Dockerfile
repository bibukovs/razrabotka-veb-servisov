FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/credit-0.0.4-SNAPSHOT.jar credit.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "credit.jar"]