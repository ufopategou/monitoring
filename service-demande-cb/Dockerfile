FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
# On copie directement le JAR que ton Mac vient de générer
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]