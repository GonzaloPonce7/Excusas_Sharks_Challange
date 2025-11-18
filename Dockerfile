# Build stage
FROM maven:3.9.5-eclipse-temurin-17 as builder

WORKDIR /app

# Copiar pom.xml
COPY pom.xml .

# Descargar dependencias
RUN mvn dependency:go-offline -B

# Copiar código fuente
COPY src ./src

# Compilar
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiar JAR desde builder
COPY --from=builder /app/target/excusas-api-0.1.0.jar excusas-api.jar

# Exposer puerto
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
  CMD wget -O- http://localhost:8080/api/health || exit 1

# Entrypoint
ENTRYPOINT ["java", "-jar", "excusas-api.jar"]
