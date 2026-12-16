# BENS Core

## Prérequis

- Docker et Docker Compose
- Java 25 et Maven (pour lancer l’app hors conteneur)

```bash
cp .env.example .env
# Éditer .env : renseigner POSTGRES_PASSWORD 
```

Ne **jamais** committer `.env`. Seul `.env.example` est versionné (sans secret).

## Démarrage (stack complète)

Depuis ce répertoire (`Bens/`) :

```bash
docker compose up --build
```

- API : http://localhost:8080  
- PostgreSQL : `localhost:5433` par défaut (port hôte ; voir `POSTGRES_PORT` dans `.env`)

Profil Spring par défaut dans Compose : **`dev`**. Pour **`prod`** : `SPRING_PROFILES_ACTIVE=prod` dans `.env`.

## App en local (IDE) + Postgres Docker

```bash
docker compose up -d postgres
set -a && source .env && set +a
export SPRING_PROFILES_ACTIVE=dev
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:${POSTGRES_PORT:-5433}/${POSTGRES_DB}
export SPRING_DATASOURCE_USERNAME=$POSTGRES_USER
export SPRING_DATASOURCE_PASSWORD=$POSTGRES_PASSWORD
mvn -pl bens-core-app spring-boot:run
```

## Évolution du Compose

Ajouter de nouveaux services (`redis`, `rabbitmq`, `bens-contract`, `bens-bridge`, …) dans `docker-compose.yml` et les références d’URL côté `bens-core` pour garder une seule commande `docker compose up`.