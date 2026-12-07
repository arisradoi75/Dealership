import { request } from "./client";
import type { RentCarRequest, Booking, MyBooking } from "../types/booking";

export function rentCar(
  requestBody: RentCarRequest,
  token: string,
): Promise<Booking> {
  return request<Booking>("/api/bookings/rent", "POST", requestBody, token);
}

export function getMyBookings(token: string): Promise<MyBooking[]> {
  return request<MyBooking[]>("/api/bookings/my", "GET", undefined, token);
}

export function returnBooking(id: number, token: string): Promise<Booking> {
  return request<Booking>(
    `/api/bookings/${id}/return`,
    "POST",
    undefined,
    token,
  );
}
