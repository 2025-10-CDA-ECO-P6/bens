# Build (monorepo parent POM)
FROM eclipse-temurin:25-jdk-jammy AS build
RUN apt-get update \
    && apt-get install -y --no-install-recommends maven \
    && rm -rf /var/lib/apt/lists/*
WORKDIR /build

COPY pom.xml .
COPY bens-domain/pom.xml bens-domain/
COPY bens-application/pom.xml bens-application/
COPY bens-infrastructure/pom.xml bens-infrastructure/
COPY bens-partner-api/pom.xml bens-partner-api/
COPY bens-dashboard-api/pom.xml bens-dashboard-api/
COPY bens-core-app/pom.xml bens-core-app/

RUN mvn -B -q dependency:go-offline -pl bens-core-app -am

COPY bens-domain/src bens-domain/src
COPY bens-application/src bens-application/src
COPY bens-infrastructure/src bens-infrastructure/src
COPY bens-partner-api/src bens-partner-api/src
COPY bens-dashboard-api/src bens-dashboard-api/src
COPY bens-core-app/src bens-core-app/src

RUN mvn -B -q package -pl bens-core-app -am -DskipTests

# Runtime
FROM eclipse-temurin:25-jre-jammy
RUN apt-get update \
    && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/*
WORKDIR /app

RUN useradd --system --uid 1001 --create-home appuser
USER appuser

COPY --from=build /build/bens-core-app/target/bens-core-app-*.jar /app/app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]