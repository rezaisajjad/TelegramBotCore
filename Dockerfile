# 1. Use a lightweight base image with JRE 17
# We use eclipse-temurin to match the JDK used in your 'build_app' stage
FROM eclipse-temurin:17-jre-alpine

# 2. Create a non-root user for security
# Spring Boot runs as root by default, which is a security risk
RUN addgroup -S spring && adduser -S spring -G spring

# 3. Set the working directory
WORKDIR /app

# 4. Copy the JAR file from the CI artifact
# The 'build_app' stage in your pipeline generates 'target/*.jar'
# Since the CI passes artifacts to this stage, the 'target' folder exists locally
COPY target/application.jar app.jar

# 5. Change ownership of the app to the non-root user
RUN chown spring:spring app.jar

# 6. Switch to the non-root user
USER spring:spring

# 7. Expose the port (Matches the port in your 'deploy_prod' stage)
EXPOSE 8080

# 8. Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]