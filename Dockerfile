# Etapa 1: Compilación con Maven Wrapper y Java 17
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app
COPY . .
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

# Etapa 2: Imagen ligera de ejecución
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Render inyecta PORT; limitamos heap para plan gratuito (512MB RAM)
ENTRYPOINT ["sh", "-c", "java -Xmx384m -Xms128m -Dspring.profiles.active=${SPRING_PROFILES_ACTIVE:-render} -Dserver.port=${PORT:-8080} -jar app.jar"]
