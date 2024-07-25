FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
COPY target/*.jar api.jar
ENTRYPOINT ["java","-Dspring.profiles.active=docker","-Dspring.liquibase.enabled=false","-Djavax.net.debug=ssl","-jar","/api.jar"]
# docker build -f docker/Dockerfile -t julioaguilarlania/sca_repository:x.y .