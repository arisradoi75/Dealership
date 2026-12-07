import { request } from "./client";
import type {
  LoginRequest,
  RegisterRequest,
  AuthResponse,
} from "../types/auth";

export function login(requestBody: LoginRequest): Promise<AuthResponse> {
  return request<AuthResponse>("/api/v1/auth/login", "POST", requestBody);
}

export function register(requestBody: RegisterRequest): Promise<AuthResponse> {
  return request<AuthResponse>("/api/v1/auth/register", "POST", requestBody);
}

export function refreshToken(token: string): Promise<AuthResponse> {
  return request<AuthResponse>("/api/v1/auth/refresh", "POST", {
    refreshToken: token,
  });
}
