FROM openjdk:17-jdk
ARG JAR_FILE=target/*.jar
COPY target/sitesmongo .jar /app/
ENTRYPOINT ["java", "-jar", "sitesmongo .jar"]
