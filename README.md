# PetClinic - Microservices Demo

Live demo (Railway) available until 28.12.2026:
https://petclinic-web-production-2bdc3519.up.railway.app/
Login for demo: `owner / test`

After this date the Railway demo expires. The project can still be run locally - see below.

## What is this?

PetClinic split into microservices. A demo project to show clean architecture,
service aggregation and deployment - not just code that compiles.

## Origin

This project is based on the public open-source Spring PetClinic sample application.

What I changed / built on top of it:
- Split the original monolith into microservices: owner-service, pet-service, visit-service, vet-service + petclinic-web
- Added aggregation endpoint on `main` - one call returns complete `OwnerDetails`
- Created lightweight `railway-deploy` branch for Railway free tier limit (5 apps)
- Added Docker Compose setup for full deployment
- Added deployment to Railway + documentation

Original project: https://github.com/spring-petclinic/spring-petclinic
## Branches - important!

### `main` - Full version
- Full microservices version
- Aggregation endpoint: `petclinic-web` calls ONE endpoint and gets complete `OwnerDetails`
  (owner + pets + visits + veterinarian + specialty) in one response
- No N+1 calls, designed for larger data

### `railway-deploy` - Demo version (running on Railway)
- Lightweight version without `owner-service` and without aggregation
- `petclinic-web` fetches owner, pets, visits and vets separately
- Reason: Railway free tier limit - 5 apps max
- With small demo data the difference is not noticeable, detail page works fully

## Tech

Java, Kotlin, Spring Boot, Spring Security, Maven, Docker, PostgreSQL / MySQL / H2

## Database

Default configuration is **PostgreSQL**.

It can be reconfigured for MySQL or for in-memory H2 via Spring profiles:
- `spring.profiles.active=postgres` - PostgreSQL (default)
- `spring.profiles.active=mysql` - MySQL
- `spring.profiles.active=h2` - H2 in-memory, no Docker needed

For local Maven run, start PostgreSQL with Docker first:

```bash
docker run -e POSTGRES_USER=petclinic -e POSTGRES_PASSWORD=petclinic -e POSTGRES_DB=petclinic -p 5432:5432 postgres:16.3Run locally - 2 ways
Option 1: Maven (for development)
mvnw is only in root. Start each service from root, each in its own terminal:bash./mvnw -pl owner-service spring-boot:run
./mvnw -pl pet-service spring-boot:run
./mvnw -pl visit-service spring-boot:run
./mvnw -pl vet-service spring-boot:run

# web - start LAST
./mvnw -pl petclinic-web spring-boot:runOr use the script (starts all services from root):bashchmod +x start-all.sh
./start-all.shOption 2: Docker Compose (for full deployment)
Starts all services + PostgreSQL in containers:bashdocker compose up --buildOpen the app
http://localhost:8080/
Login: owner / test
Owners list with paginationOwner detail: owner info + pets + visits + veterinarian
 + specialtyWhat this demonstrates
Microservices communicationAggregation vs. separate fetching - trade-offsBranching strategy for deployment limitsTwo ways to run:
 Maven for development, Docker Compose for deploymentSpring Security login, pagination, detail viewDatabase configuration via profiles - PostgreSQL / MySQL / H2
