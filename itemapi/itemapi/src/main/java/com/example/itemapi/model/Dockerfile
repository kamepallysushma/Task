FROM openjdk:17-jdk-alpine
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN ./mvnw package -DskipTests
EXPOSE 8081
CMD ["java", "-jar", "target/itemapi-0.0.1-SNAPSHOT.jar"]
