FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/*.jar /app/camel-demo.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/camel-demo.jar"]


# docker build -t camel-demo:local .
# docker run --rm -p 8080:8080 \
#   -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/postgres \
#   -e SPRING_DATASOURCE_USERNAME=postgres \
#   -e SPRING_DATASOURCE_PASSWORD=postgres \
#   camel-demo:local