# ===============================
# Stage 1: Build stage for Maven
# ===============================
FROM maven:3.9.0-eclipse-temurin-17 AS builder
WORKDIR /app

# Copy pom.xml files for dependency caching
COPY user/pom.xml user/pom.xml
COPY product/pom.xml product/pom.xml
COPY order/pom.xml order/pom.xml

# Pre-fetch dependencies
RUN mvn -f user/pom.xml dependency:go-offline
RUN mvn -f product/pom.xml dependency:go-offline
RUN mvn -f order/pom.xml dependency:go-offline

# Copy sources
COPY user/ user/
COPY product/ product/
COPY order/ order/

# Build each service separately
RUN mvn -f user/pom.xml clean package -DskipTests
RUN mvn -f product/pom.xml clean package -DskipTests
RUN mvn -f order/pom.xml clean package -DskipTests

# ===============================
# Stage 2: Runtime stage (Lightweight)
# ===============================
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Install minimal OS dependencies (if needed)
RUN apk add --no-cache bash tzdata

# Build arguments to select which service to run
ARG SERVICE=user
COPY --from=builder /app/${SERVICE}/target/*.jar app.jar

# Limit JVM memory usage for lightweight containers
ENV JAVA_OPTS="-Xms128m -Xmx256m"

# Expose ports for all services (can adjust per service in docker-compose)
EXPOSE 8081 8082 8083

# Start the selected service with memory-limited JVM
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
