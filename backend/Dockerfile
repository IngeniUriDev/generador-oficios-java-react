# backend/Dockerfile

# ETAPA 1: Construcción (Usamos una imagen completa con Maven y Java)
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
# Copiamos el pom.xml y descargamos las dependencias (esto acelera el build si no cambian)
COPY pom.xml .
RUN mvn dependency:go-offline
# Copiamos el código fuente y compilamos
COPY src ./src
RUN mvn clean package -DskipTests

# ETAPA 2: Producción (Usamos una imagen ligera solo con Java para correr)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# Copiamos el archivo .jar generado en la etapa 1
COPY --from=build /app/target/*.jar app.jar
# Exponemos el puerto 8080
EXPOSE 8080
# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]