# Online / Offline Indicator — PoC

A small proof-of-concept service that tracks "heartbeat" events from clients and exposes online/offline status for those clients. Useful for demonstrating monitoring/availability logic and for integrating into dashboards or messaging systems.

Repository: [https://github.com/salsohrab20/online-offline-indicator-poc](https://github.com/salsohrab20/online-offline-indicator-poc). ([GitHub][1])

## Contents (high level)

* Java application (Maven project). ([GitHub][2])
* `docker-compose.yml` to run required containers or the app locally in Docker. ([GitHub][3])
* Helpful `.http` files with example HTTP requests (e.g. `postHeartBeat.http`, `checkBatchStatus.http`, `checkStatusSingle.http`) to exercise the API. ([GitHub][1])

---

## Features

* Accepts heartbeat/heartbeat-like requests from clients.
* Stores and processes heartbeats to determine online/offline status.
* Endpoints to query single or batch status.
* PoC-ready, easy to extend into production patterns (persistence, auth, metrics).

---

## Tech stack

* Java (Maven). ([GitHub][2])
* Docker / Docker Compose (optional) for local orchestration. ([GitHub][3])

---

## Prerequisites

* JDK 11+ (or the JDK version declared in `pom.xml`).
* Maven (or use the included Maven wrapper `mvnw` / `mvnw.cmd`).
* Docker & Docker Compose (optional, for containerized runs).
* HTTP client (e.g. VS Code REST Client extension) to run `.http` examples, or `curl`.

---

## Quick start — local (Maven wrapper)

1. Clone repo:

```bash
git clone https://github.com/salsohrab20/online-offline-indicator-poc.git
cd online-offline-indicator-poc
```

2. Build:

```bash
./mvnw clean package
# or, on Windows:
mvnw.cmd clean package
```

3. Run:

```bash
./mvnw spring-boot:run
# or run the packaged jar:
java -jar target/*.jar
```

> Note: I assumed a Spring Boot-style run target because the repo is a Java web PoC; adapt the run command if your main class differs. (See `pom.xml` for exact packaging/run configuration.) ([GitHub][2])

---

## Quick start — Docker Compose

If you prefer Docker:

```bash
docker compose up --build
```

This will spin up the service and any other services declared in `docker-compose.yml`. Check logs for the port the app listens on (commonly `8080`). ([GitHub][3])

---

## API (examples)

Example request files are included in the repo root:

* `postHeartBeat.http` — example to send a heartbeat (POST).
* `checkStatusSingle.http` — example to query status for a single client.
* `checkBatchStatus.http` — batch status checking.

Open those `.http` files in an editor (VS Code REST Client) or copy the `curl` commands into your terminal to test the API. The exact endpoints and request/response payloads are in those files. ([GitHub][1])

### Typical endpoints (PoC-style)

> Replace with the actual endpoints from your controllers if they differ.

* `POST /heartbeat` — register a heartbeat for a client (body: client id, timestamp, optional metadata).
* `GET /status/{clientId}` — returns online/offline and last seen timestamp for a client.
* `POST /status/batch` — submit a batch of client ids to get statuses.

---

## Configuration

* Application configuration (ports, timeouts, offline-threshold minutes) is likely in `application.properties` / `application.yml` or environment variables. Update those files or pass `-D` props / env variables when running. (I couldn't view application properties due to GitHub rendering; modify according to what's in `src/main/resources`.)

---

## How it determines offline

(Example PoC behavior — confirm or adapt from your actual logic)

* Each heartbeat updates the last-seen timestamp for a client.
* A client is considered **online** if last-seen is within a configured threshold (e.g., last 60 seconds).
* A client becomes **offline** if no heartbeat has been received within that threshold.

---

## Development tips

* Use the `.http` request files included to iterate quickly. (Open in VS Code with REST Client or copy to curl.) ([GitHub][1])
* If you add a DB, update `docker-compose.yml` to orchestrate it for local dev. ([GitHub][3])

---

## Contributing

1. Fork the repo.
2. Create a branch `feat/your-feature` or `fix/issue`.
3. Write tests and update docs.
4. Open a pull request with a clear description.

---

## Contact / Support

If you want this README committed or want me to expand the API examples with real request/response bodies, tell me and I’ll update it. Alternatively, use GitHub Issues in the repository for tracking. Repo: [https://github.com/salsohrab20/online-offline-indicator-poc](https://github.com/salsohrab20/online-offline-indicator-poc). ([GitHub][1])

---
