# Java 17 runtime only; Maven builds the JAR before "docker build"
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/shopcalc.jar shopcalc.jar
USER 1000
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "shopcalc.jar"]
