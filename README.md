# Resume AI Platform

Production-grade monorepo scaffold for an AI-powered resume tailoring platform.

## Stack

- Frontend: Next.js, TypeScript, Tailwind CSS, shadcn/ui-ready structure, App Router
- Backend: Spring Boot, Java 21, Maven, MySQL, JWT-ready security foundation
- Infrastructure: Docker and Docker Compose

## Repository Layout

```text
frontend/   Next.js application
backend/    Spring Boot API
docker/     Container build files
docs/       Architecture and setup notes
```

## Local Setup

1. Copy environment templates:

```bash
cp .env.example .env
cp frontend/.env.example frontend/.env.local
cp backend/.env.example backend/.env
```

2. Replace every placeholder with local values before starting the app. Do not commit `.env`, `.env.local`, `backend/.env`, or any secrets file.

Required Docker/local variables:

- MySQL: `MYSQL_PASSWORD`, `MYSQL_ROOT_PASSWORD`, `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`
- Backend secrets: `JWT_SECRET` with at least 32 characters. Set `AI_ENABLED=true` and `GEMINI_API_KEY` when Gemini integration is enabled.
- Frontend server config: `API_BASE_URL`

3. Start the full stack with Docker:

```bash
docker compose up --build
```

4. Or run services directly:

```bash
cd frontend
npm install
npm run dev
```

```bash
cd backend
mvn spring-boot:run
```

The frontend reads configuration from `frontend/.env.local`. It intentionally uses server-side `API_BASE_URL`, not `NEXT_PUBLIC_*`, so API keys and credentials are never bundled into browser JavaScript.

The backend imports `backend/.env` for local runs and also supports real environment variables in Docker, CI, and production. Spring Boot fails startup when required database/JWT secrets are missing or still set to known placeholder values. Gemini is validated when `AI_ENABLED=true`.

## Development Commands

Frontend:

```bash
cd frontend
npm run lint
npm run typecheck
npm run build
```

Backend:

```bash
cd backend
mvn test
mvn package
```

## Notes

This commit only initializes architecture. It does not implement resume parsing, Gemini integration, authentication flows, project selection, ATS scoring, or PDF export.

## Secret Safety

- Never commit real secrets, database passwords, JWT signing keys, Gemini API keys, private keys, certificates, or local property files.
- Keep production secrets in the deployment platform secret manager, not in Git or Docker images.
- Do not create `NEXT_PUBLIC_*` variables for secrets. Anything prefixed with `NEXT_PUBLIC_` is browser-visible in Next.js.
- Rotate any credential that has ever been committed, pasted into chat, or shared outside the secret manager.
- Before pushing, run `git status --short` and verify no `.env*`, `application-local.properties`, key, PEM, certificate, or secrets files are tracked or staged.
