FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/Calculator-1.0-SNAPSHOT.jar .
CMD ["java","-jar","Calculator-1.0-SNAPSHOT.jar"]