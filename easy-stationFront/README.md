# RpaPortalFront

This project was generated with [Angular CLI](https://github.com/angular/angular-cli) version 12.2.16.

## Development server

Run `ng serve` for a dev server. Navigate to `http://localhost:4200/`. The app will automatically reload if you change any of the source files.

## Code scaffolding

Run `ng generate component component-name` to generate a new component. You can also use `ng generate directive|pipe|service|class|guard|interface|enum|module`.

## Build

Run `ng build` to build the project. The build artifacts will be stored in the `dist/` directory.

To build the application and database images from the repository root, run:

```sh
docker compose build
```

Start the services with `docker compose up -d`. They bind to localhost; the
frontend is available at `http://localhost:8081`. To use another frontend port,
set `FRONTEND_PORT` when starting Compose.

On Windows, start Docker Desktop, open Command Prompt in the repository root,
and run:

```bat
run.bat
```

The script builds the images, including the PostgreSQL image with its
Linux-normalized entrypoint, and waits for database health, API health and
the Keycloak realm. It checks running container IDs rather than matching
formatted service-list output.
If startup fails, it displays commands for inspecting the service logs.
On the first Windows start, PostgreSQL is copied from `conf/pg_data` into a
Docker-managed volume. The original directory is read-only during the import;
later database changes exist only in the Docker volume. Stop the services with
`shutdown.bat`, which preserves that volume. Back up the volume before removing
it: `docker compose down -v` deletes database data.

Compose uses PostgreSQL 16 on Debian Bookworm and the existing
`conf/keycloak_data` directory (Keycloak 24.0.1). Back up the data before
starting the services. The PostgreSQL entrypoint recreates directories omitted
from the Git snapshot; use a complete backup if they contained data. On macOS
or Linux, the default configuration uses `conf/pg_data` directly. Set
`POSTGRES_DOCKER_USER` to the UID and GID owning that directory, for example:

```sh
POSTGRES_DOCKER_USER="$(id -u):$(id -g)" docker compose up -d
```

Compose does not automatically import `conf/realm-export.json`.

## Running unit tests

Run `ng test` to execute the unit tests via [Karma](https://karma-runner.github.io).

## Running end-to-end tests

Run `ng e2e` to execute the end-to-end tests via a platform of your choice. To use this command, you need to first add a package that implements end-to-end testing capabilities.

## Further help

To get more help on the Angular CLI use `ng help` or go check out the [Angular CLI Overview and Command Reference](https://angular.io/cli) page.
