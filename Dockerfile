# Etapa 1: build (toate modulele se construiesc împreună)
FROM docker.io/library/maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn -B -q package -DskipTests

# Etapa 2: rulare (jar-ul care pornește aplicația e cel din exposition-web)
FROM docker.io/library/eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/exposition-web/target/exposition-web-*.jar app.jar
RUN useradd --system app
USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
