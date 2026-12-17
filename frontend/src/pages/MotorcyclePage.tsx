import { useEffect, useState } from "react";
import { Link } from "react-router";
import { getAllMotorcycles, deleteMotorcycle } from "../api/motorcycleApi";
import { ApiRequestError } from "../api/client";
import { useAuth } from "../context/useAuth";
import type { Motorcycle } from "../types/motorcycle";
import { MotorcycleCard } from "../components/MotorcycleCard";

type SortOrder = "none" | "asc" | "desc";

export function MotorcyclePage() {
  const { auth } = useAuth();
  const token = auth?.accessToken;

  const [motorcycles, setMotorcycles] = useState<Motorcycle[]>([]);
  const [error, setError] = useState<string | null>(null);
  const [brandFilter, setBrandFilter] = useState("");
  const [sortOrder, setSortOrder] = useState<SortOrder>("none");

  useEffect(() => {
    if (!token) return;

    getAllMotorcycles(token)
      .then((data) => {
        setMotorcycles(data);
        setError(null);
      })
      .catch(() => setError("Could not load motorcycles."));
  }, [token]);

  // Backend-ul nu are filtre pentru motociclete, așa că filtrăm și sortăm aici.
  const visible = motorcycles.filter((motorcycle) =>
    motorcycle.brand.toLowerCase().includes(brandFilter.trim().toLowerCase()),
  );
  if (sortOrder === "asc") visible.sort((a, b) => a.dailyPrice - b.dailyPrice);
  if (sortOrder === "desc") visible.sort((a, b) => b.dailyPrice - a.dailyPrice);

  function handleReset() {
    setSortOrder("none");
    setBrandFilter("");
  }

  async function handleDelete(id: number) {
    if (!token) return;
    if (!window.confirm("Delete this motorcycle?")) return;

    try {
      await deleteMotorcycle(id, token);
      setMotorcycles((current) => current.filter((item) => item.id !== id));
      setError(null);
    } catch (err) {
      setError(
        err instanceof ApiRequestError
          ? err.message
          : "Could not delete motorcycle.",
      );
    }
  }

  return (
    <div className="page">
      <h2>Motorcycles</h2>
      <Link to="/" className="back-link">
        Back to cars
      </Link>

      <div className="toolbar">
        <div className="search-form">
          <input
            type="text"
            placeholder="Brand, e.g. Honda"
            value={brandFilter}
            onChange={(e) => setBrandFilter(e.target.value)}
          />
        </div>

        <div className="sort-controls">
          <span>Sort by price:</span>
          <button type="button" onClick={() => setSortOrder("asc")}>
            Ascending
          </button>
          <button type="button" onClick={() => setSortOrder("desc")}>
            Descending
          </button>
          <button type="button" onClick={handleReset}>
            Reset
          </button>
        </div>
      </div>

      {error && <p className="alert alert-error">{error}</p>}

      {visible.length === 0 && !error && (
        <p className="empty">No motorcycles found.</p>
      )}

      <div className="car-grid">
        {visible.map((motorcycle) => (
          <MotorcycleCard
            key={motorcycle.id}
            motorcycle={motorcycle}
            onDelete={handleDelete}
          />
        ))}
      </div>
    </div>
  );
}
