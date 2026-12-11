# Run the Approval Workflow project on Windows

## 1. Requirements

Install these before running the project:

- **JDK 21 or later**. The `pom.xml` targets Java 21. A newer JDK such as 24 can be used.
- **Apache Maven 3.9 or later** and add Maven's `bin` directory to Windows `Path`.
- **Docker Desktop** (recommended) or a local MongoDB server on port `27017`.
- **MongoDB Database Tools** only if you want to import the sample JSON files using `mongoimport`.

Check Java and Maven in a new PowerShell window:

```powershell
java -version
javac -version
mvn -version
```

If `mvn` is not recognized, configure the Maven `bin` directory in Environment Variables → Path, then close and reopen PowerShell.

## 2. Open the correct project folder

Extract the ZIP. In PowerShell, change directory to the folder that contains `pom.xml`:

```powershell
cd "C:\path\to\approval-workflow-httponly-cookie-csrf"
dir
```

You should see `pom.xml`, `src`, `sample-data`, and `docker-compose.yml`.

## 3. Start MongoDB

With Docker Desktop running:

```powershell
docker compose up -d
docker ps
```

This starts MongoDB on `localhost:27017`. If you already have MongoDB running locally on that port, you can skip Docker Compose.

## 4. Import the sample data (optional)

The application can start with empty collections; importing the sample data is optional.

If MongoDB Database Tools are installed and `mongoimport` is on your PATH, run these commands from the project root:

```powershell
mongoimport --uri="mongodb://localhost:27017/approval_flow_db" --collection=users --jsonArray --file="sample-data/users.json"
mongoimport --uri="mongodb://localhost:27017/approval_flow_db" --collection=requests --jsonArray --file="sample-data/requests.json"
```

Run the import only once into an empty database. Re-importing can create duplicate records.

## 5. Build and run the Spring Boot application

From the folder containing `pom.xml`:

```powershell
mvn clean package
mvn spring-boot:run
```

Wait until the console reports that the application has started. Keep this terminal open while testing.

Alternative: after a successful package build:

```powershell
java -jar target\approval-workflow-httponly-cookie-csrf-1.0.0.jar
```

## 6. Open Swagger UI

Open this address in your browser:

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

For browser testing, first call `GET /api/auth/csrf`, then call `POST /api/auth/login`. Swagger UI is configured to read the `XSRF-TOKEN` cookie and send the `X-XSRF-TOKEN` header for write requests. The login response sets the JWT in the HttpOnly `accessToken` cookie; do not expect to read that JWT from JavaScript or copy it into the Swagger Authorize dialog.

## 7. Sample accounts

All seeded users use password `Password@123`:

| Email | Role |
|---|---|
| admin@approvalflow.test | ADMIN |
| ravi.reviewer@approvalflow.test | REVIEWER |
| meena.reviewer@approvalflow.test | REVIEWER |
| asha@approvalflow.test | USER |
| karthik@approvalflow.test | USER |
| divya@approvalflow.test | USER |
| suresh@approvalflow.test | USER (inactive; login is rejected) |

These accounts are available only after importing the sample data.

## 8. Common problems

- **`mvn` is not recognized:** add Maven's `bin` folder to the system/user `Path`; reopen the terminal.
- **Port 8080 is already in use:** stop the other application using port 8080, or set `PORT=8081` before starting.
- **MongoDB connection refused:** confirm Docker Desktop is running and `docker ps` shows the MongoDB container, or start your local MongoDB service.
- **`mongoimport` is not recognized:** install MongoDB Database Tools and add its `bin` folder to `Path`. You can also skip sample import and register a new user through the API.
- **Lombok red marks in VS Code:** install/enable the Lombok support extension and ensure the Java language server uses the JDK. Maven compilation uses the annotation processor configured in `pom.xml`.

## 9. Stop MongoDB

When finished:

```powershell
docker compose down
```

This stops the container but keeps the named Docker volume. To delete the database volume as well, use `docker compose down -v` (this permanently deletes the stored MongoDB data).
