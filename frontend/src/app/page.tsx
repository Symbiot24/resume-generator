import { env } from "@/config/env";

export default function Home() {
  return (
    <main className="min-h-screen bg-background px-6 py-10 text-foreground">
      <section className="mx-auto flex max-w-5xl flex-col gap-8">
        <div className="border-b border-border pb-6">
          <p className="text-sm font-medium text-muted-foreground">
            Architecture scaffold
          </p>
          <h1 className="mt-3 text-3xl font-semibold tracking-normal">
            Resume AI Platform
          </h1>
          <p className="mt-3 max-w-2xl text-base text-muted-foreground">
            Next.js App Router, Tailwind CSS, TypeScript, and shadcn/ui-ready
            structure are initialized without product features.
          </p>
        </div>

        <div className="grid gap-4 md:grid-cols-3">
          <div className="rounded-lg border border-border p-4">
            <p className="text-sm font-medium">Frontend</p>
            <p className="mt-2 text-sm text-muted-foreground">
              App Router and reusable component structure.
            </p>
          </div>
          <div className="rounded-lg border border-border p-4">
            <p className="text-sm font-medium">Backend</p>
            <p className="mt-2 text-sm text-muted-foreground">
              Spring Boot API boundary prepared at {env.apiBaseUrl}.
            </p>
          </div>
          <div className="rounded-lg border border-border p-4">
            <p className="text-sm font-medium">Infrastructure</p>
            <p className="mt-2 text-sm text-muted-foreground">
              Docker Compose wiring for frontend, backend, and MySQL.
            </p>
          </div>
        </div>
      </section>
    </main>
  );
}
