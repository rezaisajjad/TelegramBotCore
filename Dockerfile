# --- Stage 1: Build the application ---
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
# Copy project config
COPY pom.xml .
# Copy source code
COPY src ./src
# Build the package
RUN mvn clean package -DskipTests

# --- Stage 2: Run the application ---
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
# Copy only the built JAR from the builder stage
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]