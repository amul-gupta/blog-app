
# Step 1: Use Java 25 runtime
FROM eclipse-temurin:25-jre

# Step 2: Set working directory inside container
WORKDIR /app

# Step 3: Copy generated JAR into container
COPY target/*.jar app.jar

# Step 4: Document application port
EXPOSE 8080

# Step 5: Start Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
