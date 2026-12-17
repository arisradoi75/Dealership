import type { Motorcycle } from "../types/motorcycle";
import { useAuth } from "../context/useAuth";
import { RentForm } from "./RentForm";

type MotorcycleCardProps = {
  onDelete: (id: number) => void;
  motorcycle: Motorcycle;
};

export function MotorcycleCard({ motorcycle, onDelete }: MotorcycleCardProps) {
  const { isAdmin } = useAuth();
  return (
    <div className="car-card">
      <h3>
        {motorcycle.brand} {motorcycle.model}
      </h3>

      <p className="car-meta">
        {motorcycle.licensePlate} · {motorcycle.color} · {motorcycle.manufactureYear} ·{" "}
        {motorcycle.fuelType} ·{" "}
        {motorcycle.motorcycleType}
      </p>

      <p className="car-price">
        {motorcycle.dailyPrice} <span>/ day</span>
      </p>

      {isAdmin && (
        <div className="car-actions">
          <button
            type="button"
            className="btn-danger"
            onClick={() => onDelete(motorcycle.id)}
          >
            Delete
          </button>
        </div>
      )}

      <RentForm motorcycleId={motorcycle.id} />
    </div>
  );
}
