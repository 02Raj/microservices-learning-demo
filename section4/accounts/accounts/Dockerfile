# Base image with Java 25
FROM eclipse-temurin:25-jdk

# Image author info
LABEL org.opencontainers.image.authors="eazybytes.com"

# Copy jar into container
COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

# Run application
ENTRYPOINT ["java", "-jar", "accounts-0.0.1-SNAPSHOT.jar"]
