# Barmate
### Author: Ángela Gómez
### Last update: July 2026

This project will be based on recommending cocktails
to users depending on the drinks they have available at home.

This was built in order to practice API rests, along with the elements
needed in order to reinforce the full stack practices through technologies
such as React, Postgres, Postman, among others.

# How to run

**Prerequisites:**
- Java 17
- Maven (or use the bundled `mvnw` wrapper)
- PostgreSQL running locally

**1. Create the database**

```bash
psql -U postgres
CREATE DATABASE barmate_db;
```

**2. Configure your credentials**

Update `src/main/resources/application.yml` with your local PostgreSQL username and password:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/barmate_db
    username: postgres
    password: postgres
```

**3. Run the application**

From the project root:

```bash
mvn spring-boot:run
```

The application starts on `http://localhost:8080`. Hibernate will automatically create the database schema on first run based on the entity classes (`spring.jpa.hibernate.ddl-auto=update`).


# Architecture

The backend follows a standard layered Spring Boot structure:

- **Model** — JPA entities representing the core domain: `Ingredient`, `Cocktail`, and `CocktailIngredient` (a join entity that also stores the quantity and unit required for each ingredient in a given cocktail).
- **Repository** — Spring Data JPA interfaces for database access.
- **Service** — business logic, including the cocktail recommendation algorithm.
- **Controller** — REST endpoints exposing the API.

A cocktail is recommended when all of its `CocktailIngredient` rows are covered by the ingredients the user selected.

## Entity-Relation diagram
![Barmate ER Diagram](/barmate/src/main/resources/images/barmate_er_diagram.png)

**Note**: The ER diagram does not include the 2 enum classes (`IngredientType`, `Unit`) as they are field types, not standalone entities.

# Technologies used

- **Java 17**
- **Spring Boot 4.0.7**
    - Spring Web (REST API)
    - Spring Data JPA (persistence)
    - Spring Boot Validation (request validation)
- **PostgreSQL** — relational database
- **Hibernate** — ORM / JPA implementation
- **Lombok** — reduces boilerplate (getters, setters, constructors)
- **Maven** — dependency management and build tool
- **Postman** — manual API testing during development

