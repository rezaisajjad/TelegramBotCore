# Use a lightweight JRE (Java Runtime Environment) for the final image
FROM eclipse-temurin:17-jre-alpine

# Set working directory
WORKDIR /app

# Copy the JAR file built in the previous CI stage
# Note: Ensure your pom.xml generates a predictable jar name or use a wildcard
COPY target/*.jar app.jar

# Expose the port the application runs on
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]