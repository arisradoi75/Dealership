export type MotorcycleType = "AUTOMATIC" | "MANUAL";

export type Motorcycle = {
  id: number;
  licensePlate: string;
  brand: string;
  model: string;
  color: string;
  manufactureYear: number;
  fuelType: string;
  horsepower: number;
  dailyPrice: number;
  motorcycleType: MotorcycleType;
  rented: boolean;
};

export type AddMotorcycleRequest = Omit<Motorcycle, "id" | "rented">;
