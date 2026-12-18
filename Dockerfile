# сборка jar
FROM maven:3.9-eclipse-temurin-24 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q package -DskipTests

# запуск
FROM eclipse-temurin:24-jre
WORKDIR /app
COPY --from=build /build/target/backend-*.jar /app/app.jar
ENV DATA_FILE=/app/data/data.txt
RUN mkdir -p /app/data
VOLUME ["/app/data"]
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
