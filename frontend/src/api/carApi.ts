import { request } from "./client";
import type { Car, AddCarRequest } from "../types/car";

export function getAllCars(token: string): Promise<Car[]> {
  return request<Car[]>("/api/cars/all", "GET", undefined, token);
}

// encodeURIComponent codifica spatiile si caracterele speciale pentru URL ("Land Rover" -> "Land%20Rover")
export function getCarsByBrand(brand: string, token: string): Promise<Car[]> {
  return request<Car[]>(
    `/api/cars/brand/${encodeURIComponent(brand)}`,
    "GET",
    undefined,
    token,
  );
}

export function getCarsByPriceAsc(token: string): Promise<Car[]> {
  return request<Car[]>("/api/cars/priceAsc", "GET", undefined, token);
}

export function getCarsByPriceDesc(token: string): Promise<Car[]> {
  return request<Car[]>("/api/cars/priceDesc", "GET", undefined, token);
}

export function addCar(
  requestBody: AddCarRequest,
  token: string,
): Promise<Car> {
  return request<Car>("/api/cars/add", "POST", requestBody, token);
}

export function deleteCar(id: number, token: string): Promise<void> {
  return request<void>(`/api/cars/delete/${id}`, "DELETE", undefined, token);
}
