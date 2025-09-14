# Base image
from openjdk:17

# Set working directory inside container
WORKDIR /containerApp

# Copy the jar file from target folder into the container
COPY target/dockerRailway-0.0.1-SNAPSHOT.jar app.jar

# Run the jar file
ENTRYPOINT ["java","-jar","/containerApp/app.jar"]