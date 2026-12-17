import { request } from "./client";
import type { Motorcycle, AddMotorcycleRequest } from "../types/motorcycle";

export function getAllMotorcycles(token: string): Promise<Motorcycle[]> {
  return request<Motorcycle[]>("/api/motorcycles/all", "GET", undefined, token);
}

export function addMotorcycle(
  requestBody: AddMotorcycleRequest,
  token: string,
): Promise<Motorcycle> {
  return request<Motorcycle>("/api/motorcycles/add", "POST", requestBody, token);
}

export function deleteMotorcycle(id: number, token: string): Promise<void> {
  return request<void>(
    `/api/motorcycles/delete/${id}`,
    "DELETE",
    undefined,
    token,
  );
}
