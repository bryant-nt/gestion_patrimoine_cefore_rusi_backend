# ---- build ----
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B -DskipTests package

# ---- exécution ----
FROM eclipse-temurin:17-jre
WORKDIR /app
RUN useradd -r -u 1001 cefore && mkdir -p /app/stockage /app/logs && chown -R cefore /app
COPY --from=build /app/target/cefore-rusi-backend-*.jar app.jar
USER cefore
ENV TZ=Africa/Bujumbura JAVA_OPTS="-Xms256m -Xmx1g"
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
