import { rentCar, rentMotorcycle } from "../api/bookingApi";
import { useAuth } from "../context/useAuth";
import { useState, type FormEvent } from "react";
import { ApiRequestError } from "../api/client";

// Același formular pentru ambele: primește ori carId, ori motorcycleId.
type RentFormProps =
  | { carId: number; motorcycleId?: never }
  | { motorcycleId: number; carId?: never };

export function RentForm({ carId, motorcycleId }: RentFormProps) {
  const vehicle = carId !== undefined ? "car" : "motorcycle";
  const { auth } = useAuth();
  const token = auth?.accessToken;

  const [startDate, setStartDate] = useState("");
  const [endDate, setEndDate] = useState("");

  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  async function handleRent(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!token) return;
    setSubmitting(true);
    setError(null);
    setSuccess(null);
    try {
      if (carId !== undefined) {
        await rentCar({ carId, startDate, endDate }, token);
      } else {
        await rentMotorcycle({ motorcycleId, startDate, endDate }, token);
      }
      setSuccess(`You rented the ${vehicle}`);
    } catch (err) {
      setError(
        err instanceof ApiRequestError
          ? err.message
          : `Could not rent this ${vehicle} , ioane!`,
      );
      setStartDate("");
      setEndDate("");
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <form className="rent-form" onSubmit={handleRent}>
      <h4>Rent a {vehicle}:</h4>

      <div className="rent-fields">
        <label>
          Start:
          <input
            type="date"
            value={startDate}
            onChange={(e) => setStartDate(e.target.value)}
            required
          />
        </label>

        <label>
          End:
          <input
            type="date"
            value={endDate}
            onChange={(e) => setEndDate(e.target.value)}
            required
          />
        </label>
      </div>

      <button type="submit" className="btn-primary" disabled={submitting}>
        {submitting ? "Renting..." : "Rent"}
      </button>

      {error && <p className="alert alert-error">{error}</p>}
      {success && <p className="alert alert-success">{success}</p>}
    </form>
  );
}
