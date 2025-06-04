FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY target/*.jar api.jar
ENTRYPOINT ["java","-Dspring.profiles.active=docker","-Dspring.liquibase.enabled=false","-jar","/api.jar"]
# docker build -f Dockerfile -t julioaguilarlania/sca_repository:x.y .
