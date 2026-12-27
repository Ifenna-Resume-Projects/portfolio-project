# One image with the API and the React app, for hosts that run a live server.
FROM node:26-slim AS web
WORKDIR /app/web
COPY web/package.json web/package-lock.json ./
RUN npm ci
COPY web/ ./
RUN npm run build

FROM eclipse-temurin:21-jdk AS api
WORKDIR /app/api
COPY api/ ./
COPY content/ ../content/
COPY --from=web /app/web/dist/ src/main/resources/static/
RUN ./gradlew --no-daemon bootJar

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=api /app/api/build/libs/portfolio-0.0.1-SNAPSHOT.jar app.jar
USER nobody
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
