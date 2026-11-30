# Sum Demo

A tiny Spring Boot backend + Tailwind HTML frontend that adds two numbers.

- Backend: `GET /api/sum?a=..&b=..` → returns JSON `{ "a": ..., "b": ..., "result": ... }`
- Frontend: `src/main/resources/static/index.html` (served automatically by Spring Boot at `/`)

## Prerequisites

- **Java 21** (or newer) installed
  Check with:
  ```
  java -version
  ```
- No need to install Maven separately — this project includes the Maven Wrapper (`mvnw` / `mvnw.cmd`), which downloads the correct Maven version automatically.

## Step 1: Make the wrapper script executable (macOS/Linux only)

From the project's root folder (the one containing `mvnw`):

```
chmod +x mvnw
```

(Skip this on Windows.)

## Step 2: Run the app

**macOS/Linux:**
```
./mvnw spring-boot:run
```

**Windows (Command Prompt or PowerShell):**
```
.\mvnw.cmd spring-boot:run
```

The first run will download Maven and all dependencies, so it may take a minute or two. You'll know it's ready when you see a log line like:

```
Tomcat started on port 8080
Started DemoApplication in X seconds
```

## Step 3: Open the app

Go to:

```
http://localhost:8080
```

Enter two numbers and click **Add** — the page calls the backend and shows the result.

## Step 4: Stop the app

Press `Ctrl + C` in the terminal where it's running.

## Troubleshooting

- **Port 8080 already in use**: stop whatever else is using that port, or run with a different port:
  ```
  ./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
  ```
  then visit `http://localhost:8081`.
- **"Permission denied" running `./mvnw`**: re-run Step 2 (`chmod +x mvnw`).
- **Java version errors**: make sure `java -version` reports Java 21 or later; this project is configured to compile against Java 21.