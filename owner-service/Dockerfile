FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn -pl owner-service -am package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/owner-service/target/*-exec.jar app.jar
EXPOSE 8084
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8084} -jar app.jar"]
