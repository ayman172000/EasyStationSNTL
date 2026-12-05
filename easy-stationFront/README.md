# RpaPortalFront

This project was generated with [Angular CLI](https://github.com/angular/angular-cli) version 12.2.16.

## Development server

Run `ng serve` for a dev server. Navigate to `http://localhost:4200/`. The app will automatically reload if you change any of the source files.

## Code scaffolding

Run `ng generate component component-name` to generate a new component. You can also use `ng generate directive|pipe|service|class|guard|interface|enum|module`.

## Build

Run `ng build` to build the project. The build artifacts will be stored in the `dist/` directory.

To build both container images from the repository root, run:

```sh
docker compose build
```

Start the services with `docker compose up -d`. They bind to localhost; the
frontend is available at `http://localhost:8081`. To use another frontend port,
set `FRONTEND_PORT` when starting Compose.

Compose uses the existing `conf/pg_data` (PostgreSQL 16 on Debian Bookworm) and
`conf/keycloak_data` (Keycloak 24.0.1) directories. Back up these directories
before starting the services. The PostgreSQL entrypoint recreates directories
omitted from the Git snapshot; use a complete backup if they contained data.
On macOS or Linux, set `POSTGRES_DOCKER_USER` to
the UID and GID owning `conf/pg_data`, for example:

```sh
POSTGRES_DOCKER_USER="$(id -u):$(id -g)" docker compose up -d
```

Compose does not automatically import `conf/realm-export.json`.

### Windows

The shell scripts run inside Linux containers and must use LF line endings.
The repository's `.gitattributes` enforces LF for Git checkouts. For an existing
Windows copy with CRLF line endings, run this in PowerShell from the repository
root before restarting PostgreSQL:

```powershell
$path = Join-Path (Get-Location).Path 'postgres-entrypoint.sh'
$text = [System.IO.File]::ReadAllText($path)
[System.IO.File]::WriteAllText($path, $text.Replace("`r`n", "`n"), [System.Text.UTF8Encoding]::new($false))
docker compose up -d easy_station_db
```

## Running unit tests

Run `ng test` to execute the unit tests via [Karma](https://karma-runner.github.io).

## Running end-to-end tests

Run `ng e2e` to execute the end-to-end tests via a platform of your choice. To use this command, you need to first add a package that implements end-to-end testing capabilities.

## Further help

To get more help on the Angular CLI use `ng help` or go check out the [Angular CLI Overview and Command Reference](https://angular.io/cli) page.
