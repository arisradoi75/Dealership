import { useEffect, useState, type FormEvent } from "react";
import {
  getAllCars,
  getCarsByBrand,
  getCarsByPriceAsc,
  getCarsByPriceDesc,
  deleteCar,
} from "../api/carApi";
import { ApiRequestError } from "../api/client";
import { useAuth } from "../context/useAuth";
import type { Car } from "../types/car";
import { CarCard } from "../components/CarCard";

type SortOrder = "none" | "asc" | "desc";

export function CarPage() {
  const { auth } = useAuth();
  const token = auth?.accessToken;

  const [cars, setCars] = useState<Car[]>([]);
  const [error, setError] = useState<string | null>(null);
  const [brandInput, setBrandInput] = useState("");
  const [brandFilter, setBrandFilter] = useState("");
  const [sortOrder, setSortOrder] = useState<SortOrder>("none");

  useEffect(() => {
    if (!token) return;

    let carsRequest: Promise<Car[]>;

    if (brandFilter) carsRequest = getCarsByBrand(brandFilter, token);
    else if (sortOrder === "asc") carsRequest = getCarsByPriceAsc(token);
    else if (sortOrder === "desc") carsRequest = getCarsByPriceDesc(token);
    else carsRequest = getAllCars(token);

    carsRequest
      .then((data) => {
        setCars(data);
        setError(null);
      })
      .catch(() => setError("Could not load cars."));
  }, [token, brandFilter, sortOrder]);

  function handleSearch(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setBrandFilter(brandInput.trim());
    setSortOrder("none");
  }

  function handleSortAsc() {
    setSortOrder("asc");
    setBrandInput("");
    setBrandFilter("");
  }

  function handleSortDesc() {
    setSortOrder("desc");
    setBrandInput("");
    setBrandFilter("");
  }

  function handleReset() {
    setSortOrder("none");
    setBrandInput("");
    setBrandFilter("");
  }

  async function handleDelete(id: number) {
    if (!token) return;
    if (!window.confirm("Delete this car?")) return;

    try {
      await deleteCar(id, token);
      setCars((current) => current.filter((car) => car.id !== id));
    } catch (err) {
      setError(
        err instanceof ApiRequestError ? err.message : "Could not delete car.",
      );
    }
  }

  return (
    <section className="page-section">
      <h2>Cars</h2>

      <div className="toolbar">
        <form className="search-form" onSubmit={handleSearch}>
          <input
            type="text"
            placeholder="Brand, e.g. Tesla"
            value={brandInput}
            onChange={(e) => setBrandInput(e.target.value)}
          />
          <button type="submit" className="btn-primary">
            Search
          </button>
        </form>

        <div className="sort-controls">
          <span>Sort by price:</span>
          <button type="button" onClick={handleSortAsc}>
            Ascending
          </button>

          <button type="button" onClick={handleSortDesc}>
            Descending
          </button>

          <button type="button" onClick={handleReset}>
            Reset
          </button>
        </div>
      </div>

      {error && <p className="alert alert-error">{error}</p>}

      {cars.length === 0 && !error && <p className="empty">No cars found.</p>}

      <div className="car-grid">
        {cars.map((car) => (
          <CarCard key={car.id} car={car} onDelete={handleDelete} />
        ))}
      </div>
    </section>
  );
}
