# How to Run the Backend (Spring Boot API)

This is the "Brain" of the Project Task Manager. It handles the database and logic.

## Step 1: Install Java
Make sure you have **Java 17** (or newer) installed.
*   To check, type `java -version` in your terminal.

## Step 2: Database Setup (MySQL)
1.  Make sure you have **MySQL** running (I used XAMPP).
2.  Login to your MySQL.
3.  Copy and run the code from the file `queries.sql` (found in this folder).
    *   This will create a database called `taskmanager`.
    *   It will also create the tables: `users`, `projects`, and `tasks`.

## Step 3: Configure Connection
Open the file `src/main/resources/application.properties`.
Check that the username and password match YOUR MySQL:

```properties
spring.datasource.username=root
spring.datasource.password=password  <-- CHANGE THIS to your real password
```

## Step 4: Run the Server
Open this folder in your terminal and type:

### On Windows:
```cmd
mvnw spring-boot:run
```

### On Mac/Linux:
```bash
./mvnw spring-boot:run
```

*Note: The first time usually takes a few minutes to download helper files.*

Or you can run it using the RUN button in your IDE (I use IntelliJ Idea).

## Step 5: Verify
Once you see logs stopping and a message like `Started TaskmanagerApplication`, open your browser to:

👉 **[http://localhost:8080/api](http://localhost:8080/api)**

(It might show a "404" or "White Label Error"—that is GOOD. It means the server is running!)
