FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
RUN apt-get update && \
    apt-get install -y curl netcat-openbsd && \
    curl -L -o /usr/local/bin/zbctl https://github.com/camunda/zeebe/releases/download/8.5.22/zbctl && \
    chmod +x /usr/local/bin/zbctl && \
    apt-get remove -y curl && \
    apt-get autoremove -y && \
    apt-get clean
COPY --from=build /app/target/*.jar app.jar
CMD ["java", "-jar", "/app/app.jar"]
