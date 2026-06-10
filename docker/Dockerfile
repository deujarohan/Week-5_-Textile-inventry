FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY backend/pom.xml backend/pom.xml
RUN mvn -pl backend -am dependency:go-offline
COPY backend backend
RUN mvn -pl backend -am clean package -DskipTests

FROM eclipse-temurin:21-jre
RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/* \
    && useradd --system --uid 10001 textile
WORKDIR /app
COPY --from=build /workspace/backend/target/backend-*.jar app.jar
USER textile
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=3s --retries=5 CMD curl --fail --silent http://localhost:8080/actuator/health || exit 1
ENTRYPOINT ["java","-XX:MaxRAMPercentage=75","-jar","/app/app.jar"]
