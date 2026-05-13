# Architecture

This monorepo is organized around clear service boundaries.

## Folders

- `frontend`: Next.js App Router client application.
- `backend`: Spring Boot API application.
- `docker`: Container build files.
- `docs`: Architecture and setup notes.

## Backend Layers

- `controller`: HTTP adapters.
- `service`: Application use cases.
- `repository`: Persistence adapters.
- `domain`: Business entities and value objects.
- `dto`: Request and response contracts.
- `security`: JWT authentication and authorization support.
- `common.exception`: Shared API error handling.

Controllers should depend on services, services should depend on repositories, and DTOs should isolate transport contracts from domain models.

## Frontend Structure

- `src/app`: App Router routes, layouts, and route-level loading/error files.
- `src/components`: Reusable UI and layout components.
- `src/config`: Environment-derived frontend configuration.
- `src/lib`: Shared utilities.
- `src/services`: API clients and integration adapters.
- `src/types`: Shared TypeScript types.

The frontend is prepared for shadcn/ui with `components.json`, CSS variables, path aliases, and a `cn` utility.
