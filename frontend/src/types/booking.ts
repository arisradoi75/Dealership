export type BookingStatus = "ACTIVE" | "CANCELLED" | "COMPLETED";

export type Booking = {
  id: number;
  renterId: number;
  carId: number | null;
  motorcycleId?: number | null;
  startDate: string;
  endDate: string;
  totalPrice: number;
  status: BookingStatus;
};

export type RentCarRequest = {
  carId: number;
  startDate: string;
  endDate: string;
};

export type MyBooking = {
  bookingId: number;
  carId: number | null;
  motorcycleId?: number | null;
  licensePlate: string;
  brand: string;
  model: string;
  startDate: string;
  endDate: string;
  totalPrice: number;
  status: BookingStatus;
};

export type RentMotorcycleRequest = {
  motorcycleId: number;
  startDate: string;
  endDate: string;
};
