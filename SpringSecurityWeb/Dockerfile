FROM eclipse-temurin:17-jre-focal
ARG JAR_FILE=target/SpringSecurityWeb-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app_seguridad.jar
EXPOSE 3013
ENTRYPOINT ["java", "-Dspring.cloud.client.ip-address=34.59.44.227", "-jar", "app_seguridad.jar"]
