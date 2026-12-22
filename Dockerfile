# Use Java 21 JDK
FROM eclipse-temurin:21-jdk

# testing the Webhook

# Working directory inside container
WORKDIR /app

# Copy the Spring Boot JAR
COPY target/PersonsManagementApplication-0.0.1-SNAPSHOT.jar app.jar

# Application port
EXPOSE 8080

# Start Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
