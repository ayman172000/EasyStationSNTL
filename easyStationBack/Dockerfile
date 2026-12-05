# =========================
# Build stage
# =========================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /workspace

# Copy only pom.xml first (better caching)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source and build
COPY src src
RUN mvn package -DskipTests


# =========================
# Runtime stage
# =========================
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy the built JAR from build stage
COPY --from=build /workspace/target/EasyStation-0.0.1-RC.jar app.jar

EXPOSE 9090

# Run the application
CMD ["java", "-jar", "app.jar"]
