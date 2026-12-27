FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY target/tp8-monitoring-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
