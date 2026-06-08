# ============================================================
# Multi-stage Dockerfile for User Service
# Stage 1: build with Maven; Stage 2: run a slim JRE image.
# ============================================================

# ---- Stage 1: Build ----
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace

# Copy pom first to leverage Docker layer caching for dependencies
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Copy sources and build the executable jar
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# ---- Stage 2: Runtime ----
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Create a non-root user for security
RUN addgroup -S app && adduser -S app -G app
USER app

COPY --from=build /workspace/target/user-service.jar app.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
