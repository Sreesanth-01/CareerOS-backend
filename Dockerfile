#Build stage - to obtain the jar file
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

#runtime stage

# -jre because we already have the jar file so no need of compiler. JRE provides runtime alone without compiler.
FROM eclipse-temurin:24-jre   

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT [ "java","-jar","app.jar" ]