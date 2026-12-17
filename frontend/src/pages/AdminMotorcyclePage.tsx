import { useState, type FormEvent } from "react";
import { Link } from "react-router";
import { addMotorcycle } from "../api/motorcycleApi";
import { ApiRequestError } from "../api/client";
import { useAuth } from "../context/useAuth";
import type { MotorcycleType } from "../types/motorcycle";

export function AdminMotorcyclePage() {
  const { auth } = useAuth();
  const token = auth?.accessToken;

  const [licensePlate, setLicensePlate] = useState("");
  const [brand, setBrand] = useState("");
  const [model, setModel] = useState("");
  const [color, setColor] = useState("");
  const [manufactureYear, setManufactureYear] = useState("");
  const [fuelType, setFuelType] = useState("");
  const [horsepower, setHorsepower] = useState("");
  const [dailyPrice, setDailyPrice] = useState("");
  const [motorcycleType, setMotorcycleType] = useState<MotorcycleType>("MANUAL");

  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  function resetForm() {
    setLicensePlate("");
    setBrand("");
    setModel("");
    setColor("");
    setManufactureYear("");
    setFuelType("");
    setHorsepower("");
    setDailyPrice("");
    setMotorcycleType("MANUAL");
  }

  async function handleAddMotorcycle(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!token) return;
    setSubmitting(true);
    setError(null);
    setSuccess(null);
    try {
      const motorcycle = await addMotorcycle(
        {
          licensePlate,
          brand,
          model,
          color,
          manufactureYear: Number(manufactureYear),
          fuelType,
          horsepower: Number(horsepower),
          dailyPrice: Number(dailyPrice),
          motorcycleType,
        },
        token,
      );
      setSuccess(`${motorcycle.brand} ${motorcycle.model} was added.`);
      resetForm();
    } catch (err) {
      setError(
        err instanceof ApiRequestError ? err.message : "Could not add the motorcycle.",
      );
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <div className="page">
      <h2>Add motorcycle:</h2>

      <form className="card admin-form" onSubmit={handleAddMotorcycle}>
        <input
          type="text"
          placeholder="License plate"
          value={licensePlate}
          onChange={(e) => setLicensePlate(e.target.value)}
          required
        />

        <input
          type="text"
          placeholder="Brand"
          value={brand}
          onChange={(e) => setBrand(e.target.value)}
          required
        />

        <input
          type="text"
          placeholder="Model"
          value={model}
          onChange={(e) => setModel(e.target.value)}
          required
        />

        <input
          type="text"
          placeholder="Color"
          value={color}
          onChange={(e) => setColor(e.target.value)}
          required
        />

        <input
          type="number"
          placeholder="Manufacture Year"
          value={manufactureYear}
          onChange={(e) => setManufactureYear(e.target.value)}
          required
        />

        <input
          type="text"
          placeholder="Fuel type:"
          value={fuelType}
          onChange={(e) => setFuelType(e.target.value)}
          required
        />

        <input
          type="number"
          placeholder="Horsepower"
          value={horsepower}
          onChange={(e) => setHorsepower(e.target.value)}
          required
        />

        <input
          type="number"
          placeholder="Daily Price"
          value={dailyPrice}
          onChange={(e) => setDailyPrice(e.target.value)}
          required
        />
        <select
          value={motorcycleType}
          onChange={(e) => setMotorcycleType(e.target.value as MotorcycleType)}
        >
          <option value="MANUAL">Manual</option>
          <option value="AUTOMATIC">Automatic</option>
        </select>

        <button
          type="submit"
          className="btn-primary form-submit"
          disabled={submitting}
        >
          {submitting ? "Adding..." : "Add motorcycle"}
        </button>
      </form>

      {error && <p className="alert alert-error">{error}</p>}
      {success && <p className="alert alert-success">{success}</p>}

      <Link to="/motorcycles" className="back-link">
        Back to motorcycles
      </Link>
    </div>
  );
}
