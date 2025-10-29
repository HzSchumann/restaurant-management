# Dockerfile
FROM maven:3.9.4-eclipse-temurin-17 AS build
WORKDIR /app

# Copia o código fonte
COPY pom.xml .
COPY src ./src

# Build do projeto
RUN mvn clean package -DskipTests

# Rodar a aplicação
FROM eclipse-temurin:17-jdk
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]
