# Alok Shukla — Java Full Stack Developer Portfolio

A Spring Boot + Hibernate portfolio website. All content (skills, experience,
education, projects, certificates) is stored as JPA entities in a database
and rendered server-side with Thymeleaf.

## Tech stack
- Java 17
- Spring Boot 3.3 (Web, Data JPA, Thymeleaf)
- Hibernate (via Spring Data JPA)
- H2 (default, in-memory, zero setup) / MySQL (optional profile)
- Maven

## Project structure
```
src/main/java/com/alok/portfolio/
  entity/        JPA entities: Skill, Experience, Education, Project, Certificate
  repository/    Spring Data JPA repositories
  config/        DataLoader — seeds the DB with your resume data on startup
  controller/    PortfolioController — renders the home page
src/main/resources/
  templates/index.html   Thymeleaf template (all sections)
  static/css/style.css   Dark IDE-themed styling
  application.properties         Default config (H2, runs instantly)
  application-mysql.properties   MySQL profile
```

## Run it (fastest way — no database setup needed)

```bash
mvn spring-boot:run
```

Then open **http://localhost:8086/#contact** in your browser.

The app uses an in-memory H2 database by default, so `DataLoader` seeds your
resume data fresh every time you start it — nothing to configure.

## Run it with MySQL instead

1. Edit `src/main/resources/application-mysql.properties` — set your MySQL
   username/password.
2. Run:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=mysql
   ```
   This creates a `portfolio_db` database automatically and Hibernate will
   create the tables (`ddl-auto=update`).

## Building a runnable JAR

```bash
mvn clean package
java -jar target/portfolio-1.0.0.jar
```