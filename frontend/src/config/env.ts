const forbiddenPublicSecretPattern =
  /^NEXT_PUBLIC_.*(?:SECRET|PASSWORD|TOKEN|PRIVATE|CREDENTIAL|API_KEY|KEY)$/i;

function assertServerRuntime() {
  if (typeof window !== "undefined") {
    throw new Error("Server environment configuration was imported by browser code.");
  }
}

function assertNoPublicSecrets() {
  const exposedSecretNames = Object.keys(process.env).filter((name) =>
    forbiddenPublicSecretPattern.test(name)
  );

  if (exposedSecretNames.length > 0) {
    throw new Error(
      `Refusing to start with secret-like NEXT_PUBLIC variables: ${exposedSecretNames.join(", ")}`
    );
  }
}

function requiredEnv(name: string) {
  const value = process.env[name];

  if (!value || value.trim().length === 0) {
    throw new Error(`Missing required environment variable: ${name}`);
  }

  return value;
}

assertServerRuntime();
assertNoPublicSecrets();

export const env = {
  apiBaseUrl: requiredEnv("API_BASE_URL")
} as const;
