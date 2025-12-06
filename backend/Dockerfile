# Multi-stage build for backend
FROM maven:3.8-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENV DB_PASSWORD=password \
    JWT_SECRET=abctelecom-billing-system-secret-key-2024-production

ENTRYPOINT ["java", "-jar", "app.jar"]
