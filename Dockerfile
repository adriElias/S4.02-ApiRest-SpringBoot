# ============================================================
# Stage 1: Build
# ============================================================
FROM maven:3.9.6-eclipse-temurin-21 AS build

WORKDIR /app

# Copy pom.xml first to leverage Docker layer caching:
# dependencies are only re-downloaded when pom.xml changes
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Copy source code and package the application
COPY src/ src/
RUN mvn -B -DskipTests clean package

# ============================================================
# Stage 2: Runtime
# ============================================================
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy only the JAR produced in the build stage
COPY --from=build /app/target/fruit-api-h2-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

