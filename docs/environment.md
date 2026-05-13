# Environment

Copy `.env.example` to `.env` for Docker-based local development.

For direct local runs, copy `backend/.env.example` to `backend/.env` and `frontend/.env.example` to `frontend/.env.local`.

All example files contain placeholders only. Replace them locally before starting services.

## Required Variables

- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `JWT_SECRET`
- `API_BASE_URL`

Set `AI_ENABLED=true` and provide `GEMINI_API_KEY` when Gemini integration is enabled.

## Rules

- Keep real database passwords, JWT secrets, Gemini API keys, certificates, and private keys out of source control.
- Do not expose secrets with `NEXT_PUBLIC_*`; those values are bundled for the browser.
- Use deployment secret managers for production.
- Rotate any credential that was ever committed or shared.
