import type { Car } from "../types/car";
import { useAuth } from "../context/useAuth";
import { RentForm } from "./RentForm";

type CarCardProps = {
  onDelete: (id: number) => void;
  car: Car;
};

export function CarCard({ car, onDelete }: CarCardProps) {
  const { isAdmin } = useAuth();
  return (
    <div className="car-card">
      <h3>
        {car.brand} {car.model}
      </h3>

      <p className="car-meta">
        {car.licensePlate} · {car.color} · {car.manufactureYear} ·{" "}
        {car.fuelType}
      </p>

      <p className="car-price">
        {car.dailyPrice} <span>/ day</span>
      </p>

      {isAdmin && (
        <div className="car-actions">
          <button
            type="button"
            className="btn-danger"
            onClick={() => onDelete(car.id)}
          >
            Delete
          </button>
        </div>
      )}

      <RentForm carId={car.id} />
    </div>
  );
}
