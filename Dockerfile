# Use an official, stable Java runtime environment
FROM eclipse-temurin:21-jre
# Install X11 rendering libraries
RUN apt-get update && apt-get install -y \
    libxtst6 \
    libxrender1 \
    libxi6 \
    libfreetype6 \
    libxext6 \
    libx11-6 \
    libxxf86vm1 \
    fontconfig fonts-dejavu \
    && rm -rf /var/lib/apt/lists/*
# Set the working directory inside the container
WORKDIR /app
# Copy your locally pre-compiled JAR into the image
COPY target/SE481-CI-CD-1.0-SNAPSHOT.jar se481-snake.jar
ENTRYPOINT ["java", "-jar", "se481-snake.jar"]
