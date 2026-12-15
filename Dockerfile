# Use an official lightweight Java 17 runtime image
FROM eclipse-temurin:17-jre-alpine

# Set the working directory inside the container
WORKDIR /app

# Copy the compiled JAR file from Maven's target folder into the container
COPY target/interest-calculator-1.0-SNAPSHOT.jar app.jar

# Command to run the Java application
ENTRYPOINT ["java", "-jar", "app.jar"]
