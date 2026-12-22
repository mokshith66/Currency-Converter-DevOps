FROM eclipse-temurin:25-jre

WORKDIR /app

COPY target/currency-converter.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
