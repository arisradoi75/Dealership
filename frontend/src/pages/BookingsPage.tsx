import { useEffect, useState } from "react";
import { Link } from "react-router";
import { useAuth } from "../context/useAuth";
import { getMyBookings, returnBooking } from "../api/bookingApi";
import { ApiRequestError } from "../api/client";
import type { MyBooking } from "../types/booking";

export function BookingsPage() {
  const { auth } = useAuth();
  const token = auth?.accessToken;

  const [error, setError] = useState<string | null>(null);
  const [bookings, setBookings] = useState<MyBooking[]>([]);

  useEffect(() => {
    if (!token) return;

    getMyBookings(token)
      .then((data) => {
        setBookings(data);
        setError(null);
      })
      .catch(() => setError("Colud not load your bookings"));
  }, [token]);

  async function handleReturn(id: number) {
    if (!token) return;
    if (!window.confirm("Return this vehicle?")) return;

    try {
      await returnBooking(id, token);
      setBookings((current) =>
        current.map((booking) =>
          booking.bookingId === id
            ? { ...booking, status: "COMPLETED" }
            : booking,
        ),
      );
      setError(null);
    } catch (err) {
      setError(
        err instanceof ApiRequestError
          ? err.message
          : "Could not return the vehicle.",
      );
    }
  }

  return (
    <div className="page">
      <h2>My bookings:</h2>
      <Link to="/" className="back-link">
        Back to cars
      </Link>

      {error && <p className="alert alert-error">{error}</p>}

      {bookings.length === 0 && !error && (
        <p className="empty">No bookings yet.</p>
      )}

      <div className="booking-list">
        {bookings.map((booking) => (
          <div className="booking-card" key={booking.bookingId}>
            <div className="booking-info">
              <h3>
                {booking.brand} {booking.model}
              </h3>
              <p className="booking-meta">
                {booking.licensePlate} · {booking.startDate} →{" "}
                {booking.endDate} · {booking.totalPrice}
              </p>
            </div>

            <div className="booking-side">
              <span
                className={`badge badge-${booking.status.toLowerCase()}`}
              >
                {booking.status}
              </span>
              {booking.status === "ACTIVE" && (
                <button
                  type="button"
                  onClick={() => handleReturn(booking.bookingId)}
                >
                  Return
                </button>
              )}
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
