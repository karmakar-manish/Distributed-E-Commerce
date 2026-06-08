# Base image with Java
FROM eclipse-temurin:21 

# APP jar location inside container
COPY target/user-0.0.1-SNAPSHOT.jar app.jar 

# Run application 
ENTRYPOINT [ "java", "-jar", "/app.jar" ]