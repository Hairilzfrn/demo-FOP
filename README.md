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

## Step 1: Open a terminal in VS Code

1. Open VS Code.
2. Open the parent folder you want to clone into (**File → Open Folder...**).
3. Open the integrated terminal: **Terminal → New Terminal** (or press `` Ctrl+` `` on Windows/Linux, `` Cmd+` `` on Mac).

## Step 2: Clone the repository

In that terminal, run:

```
git clone https://github.com/Hairilzfrn/demo-FOP.git
cd demo-FOP
```

> This clones the project into a `demo-FOP` folder.
> If the repository is private, you need access to it. Otherwise, an admin can make it public via the GitHub repo's **Settings → General → Danger Zone → Change visibility**.

## Step 3: Make the wrapper script executable (macOS/Linux only)

From the project's root folder (the one containing `mvnw`):

```
chmod +x mvnw
```

(Skip this on Windows.)

## Step 4: Run the app

**macOS/Linux:**
```
./mvnw spring-boot:run
```

**Windows (Command Prompt or PowerShell):**
```
mvnw.cmd spring-boot:run
```

The first run will download Maven and all dependencies, so it may take a minute or two. You'll know it's ready when you see a log line like:

```
Tomcat started on port 8080
Started DemoApplication in X seconds
```

## Step 5: Open the app

Go to:

```
http://localhost:8080
```

Enter two numbers and click **Add** — the page calls the backend and shows the result.

## Step 6: Stop the app

Press `Ctrl + C` in the terminal where it's running.

## How the project works

### Project structure

```
demo-FOP/
├── mvnw, mvnw.cmd                        # Maven wrapper scripts — no need to install Maven
├── pom.xml                               # Build config: dependencies, Java version, plugins
├── src/
│   └── main/
│       ├── java/com/example/demo/
│       │   ├── DemoApplication.java      # Entry point — starts the embedded web server
│       │   └── functionSum/
│       │       └── SumController.java    # Controller — handles GET /api/sum
│       └── resources/
│           ├── application.properties    # App config (app name, max header size)
│           └── static/
│               └── index.html            # Frontend page (served at http://localhost:8080)
└── README.md
```

> `DemoApplication` (annotated `@SpringBootApplication`) is the entry point that starts the embedded server. If your copy doesn't include it yet, add it under `com/example/demo/`.

### How a request flows

1. **You open `http://localhost:8080`.** Spring Boot serves `index.html` from `src/main/resources/static/` automatically — no routing code needed for static files.
2. **The page shows two number inputs and an "Add" button.** It is plain HTML + Tailwind (from a CDN) + a little JavaScript.
3. **You click Add.** The JavaScript uses `fetch()` to call:
   ```
   GET /api/sum?a=<numberA>&b=<numberB>
   ```
4. **`SumController` handles the request.** `@RestController` means "return JSON automatically", `@GetMapping("/api/sum")` maps the URL to the `sum()` method, and `@RequestParam` reads `a` and `b` from the query string. The method adds them and returns `{ "a": ..., "b": ..., "result": ... }`.
5. **The page displays the result.** The JavaScript reads the JSON and writes it into the page.

The backend is just one small controller class — no database and no extra layers — so you can see the full request/response loop clearly before adding more features.

## Troubleshooting

- **Port 8080 already in use**: stop whatever else is using that port, or run with a different port:
  ```
  ./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
  ```
  then visit `http://localhost:8081`.
- **"Permission denied" running `./mvnw`**: re-run Step 3 (`chmod +x mvnw`).
- **Java version errors**: make sure `java -version` reports Java 21 or later; this project is configured to compile against Java 21.
