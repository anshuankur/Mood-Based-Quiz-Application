# Mood-Based Quiz System (Java Swing + JDBC + MySQL)

This is a desktop application using Java Swing for UI and JDBC for database connectivity.

## Prerequisites
- Java Development Kit (JDK) 17+ (8+ also works)
- MySQL Server 8.x running locally
- MySQL Connector/J (JDBC driver) JAR (e.g., `mysql-connector-j-8.4.0.jar`)

## 1) Database Setup
There are two SQL scripts in `scripts/`:
- `scripts/001_create_schema.sql` creates the `quizdb` database and `questions` table
- `scripts/002_seed_questions.sql` inserts example questions for NORMAL and STORY modes

Run them using your preferred MySQL client (MySQL Shell, CLI, or Workbench). For example:
- Open your MySQL client and execute:
  - `scripts/001_create_schema.sql`
  - `scripts/002_seed_questions.sql`

After running, you should have:
- Database: `quizdb`
- Table: `questions` with both NORMAL and STORY entries

## 2) Configure DB Credentials
Open `src/quiz/DBConnection.java` and set your local MySQL credentials:
\`\`\`java
private static final String URL = "jdbc:mysql://localhost:3306/quizdb?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASSWORD = "YOUR_PASSWORD";
\`\`\`

If you use a different user, replace `root` and `PASSWORD` accordingly.

## 3) Compile
Place your MySQL Connector/J JAR in a local `lib/` folder (e.g., `lib/mysql-connector-j-8.4.0.jar`), then compile:

- macOS/Linux:
\`\`\`
javac -cp "lib/mysql-connector-j-8.4.0.jar:." -d out src/quiz/*.java
\`\`\`

- Windows (use `;` for the classpath separator):
\`\`\`
javac -cp "lib\\mysql-connector-j-8.4.0.jar;." -d out src\\quiz\\*.java
\`\`\`

This compiles classes into the `out/` directory.

## 4) Run
- macOS/Linux:
\`\`\`
java -cp "lib/mysql-connector-j-8.4.0.jar:out" quiz.Main
\`\`\`

- Windows:
\`\`\`
java -cp "lib\\mysql-connector-j-8.4.0.jar;out" quiz.Main
\`\`\`

The app opens with a Home screen letting you choose Normal Mode or Story Mode.
- Normal Mode: answer questions; your score increments for correct answers.
- Story Mode: includes a story intro, shows remaining lives (starts with 3), ends early if lives reach 0.

## Troubleshooting
- Communications link failure: ensure MySQL is running and the URL/port is correct.
- Access denied: verify `USER`/`PASSWORD` and privileges for the `quizdb` database.
- No questions found: confirm both SQL scripts ran successfully and `questions` table contains rows.
