# Literalura

**Literalura** is a Java Spring Boot application for consulting, saving, and viewing classic books and authors using the Gutendex API and a PostgreSQL database. It features an enhanced console interface with color output and robust duplicate validation for books.

## Features

- Search books by title and save them to the database.
- List all saved books and authors.
- Query authors alive in a specific year.
- Count books by language.
- Robust duplicate prevention for books (by title and language).
- Enhanced console UI with colors.
- Uses PostgreSQL as the database.

## Requirements

- Java 17+ (Java 24 recommended)
- Maven
- PostgreSQL (installed and running)

## Installation

1. Clone the repository:

   ```bash
   git clone <YOUR_PRIVATE_REPOSITORY_URL>
   cd literalura
   ```

2. Create the database and user in PostgreSQL:

   ```sql
   CREATE DATABASE <your_database>;
   CREATE USER <your_user> WITH ENCRYPTED PASSWORD '<your_password>';
   GRANT ALL PRIVILEGES ON DATABASE <your_database> TO <your_user>;
   ```

3. Configure your database credentials in the `application.properties` file.
   > **Note:** Keep this file private (do not commit it to the repository if you have `.gitignore` including `application.properties`).

   Example configuration (**replace with your own values**):

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/<your_database>
   spring.datasource.username=<your_user>
   spring.datasource.password=<your_password>
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
   ```

4. Run the application:

   ```bash
   mvn spring-boot:run
   ```

## Usage

When started, the app displays a menu in the console.
Follow the prompts to search books, list authors, query by language, etc.

---

## Security

Your database credentials (`application.properties`) **should not be committed** to any public repository.
Keep this file private; it is protected with `.gitignore`, but always double-check before pushing.

---


## License

Academic project for Alura Challenge.
Personal and educational use only.
