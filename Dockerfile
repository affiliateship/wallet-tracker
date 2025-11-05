# Stage 1: Build the application
FROM gradle:7.5.0-jdk17 AS builder

# Set the working directory
WORKDIR /app

# Copy the Gradle wrapper and other files needed for the build
COPY gradlew ./
COPY gradle ./gradle

# Copy the source code
COPY build.gradle settings.gradle ./
COPY src ./src

# Build the application
RUN ./gradlew build

# Stage 2: Create the final image
FROM eclipse-temurin:17-jdk-jammy


# Set the working directory
WORKDIR /app

# Copy the built JAR file from the builder stage
COPY --from=builder /app/build/libs/*.jar ./app.jar

# Set the main class to run your application
ENTRYPOINT ["java", "-jar", "app.jar"]