# ===== STAGE 1: build =====
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app


# Cacheo de dependencias
COPY pom.xml .
RUN mvn -q -e -B -DskipTests dependency:go-offline


# Copiamos el código y construimos
COPY . .
RUN mvn -q -e -B -DskipTests package


# ===== STAGE 2: runtime =====
FROM eclipse-temurin:17-jre
WORKDIR /app


# Zona horaria y certificados del sistema (opcional pero recomendado)
RUN apt-get update && apt-get install -y ca-certificates tzdata && rm -rf /var/lib/apt/lists/*
ENV TZ=America/Santiago


# Donde montaremos el Wallet dentro del contenedor
ENV TNS_ADMIN=/opt/oracle/wallet
RUN mkdir -p ${TNS_ADMIN}


# Copiamos el JAR reempacado por Spring Boot
COPY --from=build /app/target/salud-service-0.0.1-SNAPSHOT.jar app.jar


EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar","--spring.profiles.active=prod"]