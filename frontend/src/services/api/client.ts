import { env } from "@/config/env";

export const apiClientConfig = {
  baseUrl: env.apiBaseUrl
} as const;
