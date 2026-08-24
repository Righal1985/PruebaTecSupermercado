FROM eclipse-temurin:21-jdk-alpine
ARG JAR_FILE=target/PruebaTecSupermercado-0.0.1.jar
COPY ${JAR_FILE} app_pruebatecsuper.jar

# Exponemos el puerto 8080 que usa Spring Boot
EXPOSE 8080

# Comando para arrancar la aplicación
ENTRYPOINT ["java", "-jar", "app_pruebatecsuper.jar"]