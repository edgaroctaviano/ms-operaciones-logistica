# ---------- Etapa 1: build ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# Copiar solo el pom primero: Docker cachea las dependencias
# y no las vuelve a descargar si solo cambias el codigo.
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src
RUN mvn -B clean package -DskipTests

# ---------- Etapa 2: runtime ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# Usuario sin privilegios (buena practica de seguridad)
RUN groupadd --system app && useradd --system --gid app app \
    && mkdir -p /app/uploads \
    && chown -R app:app /app
USER app

COPY --from=build --chown=app:app /workspace/target/*.jar app.jar

EXPOSE 8080

# MaxRAMPercentage hace que la JVM respete el limite de memoria del contenedor
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
