# Build stage
FROM maven:3.8.5-openjdk-17 AS build

# Set the working directory to /workspace
WORKDIR /workspace

# Copy the pom.xml and the source code
COPY pom.xml .
COPY src src

# Build the application using Maven with -DskipTests
RUN mvn package -DskipTests

# Application stage
FROM openjdk:8-jdk-alpine

# Set the working directory to /app
WORKDIR /app

# Copy the generated JAR from the build stage to /app
COPY --from=build /workspace/target/ConfService-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8888

# Define the command to run the application
CMD ["java", "-jar", "app.jar"]



