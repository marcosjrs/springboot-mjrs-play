# Etapa 1: Build con Gradle 9.9.4 y JDK 25 (compilacion)
FROM gradle:9.9.4-jdk25 AS build
COPY --chown=gradle:gradle . /app
WORKDIR /app
RUN gradle bootJar --no-daemon

# Etapa 2: Runtime con JRE 25 (ejecucion)
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar mjrs-play.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "mjrs-play.jar"]