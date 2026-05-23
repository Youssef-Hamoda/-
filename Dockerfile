# Stage 1 — Build
# maven starting image
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
COPY resources ./resources
RUN mvn clean package -DskipTests

# Stage 2 — Run
# shave to smaller image to run jar
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/schedule-parser-1.0.jar app.jar
COPY --from=build /app/resources ./resources
ENTRYPOINT ["java", "-jar", "app.jar"]