export type CarType = "FUEL" | "ELECTRIC";

export type Car = {
  id: number;
  licensePlate: string;
  brand: string;
  model: string;
  color: string;
  manufactureYear: number;
  fuelType: string;
  horsepower: number;
  dailyPrice: number;
  carType: CarType;
};

export type AddCarRequest = {
  licensePlate: string;
  brand: string;
  model: string;
  color?: string;
  manufactureYear: number;
  fuelType?: string;
  horsepower: number;
  dailyPrice: number;
  carType: CarType;
};
