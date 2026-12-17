import { LoginPage } from "./pages/LoginPage";
import { RegisterPage } from "./pages/RegisterPage";
import { useAuth } from "./context/useAuth";
import { Route, Routes, Navigate, Link } from "react-router";
import { CarPage } from "./pages/CarPage";
import { AdminPage } from "./pages/AdminPage";
import { BookingsPage } from "./pages/BookingsPage";
import { MotorcyclePage } from "./pages/MotorcyclePage";
import { AdminMotorcyclePage } from "./pages/AdminMotorcyclePage";

function App() {
  const { auth, isAuthenticated, isAdmin, logout } = useAuth();

  return (
    <Routes>
      <Route
        path="/"
        element={
          isAuthenticated ? (
            <div className="page">
              <header className="page-header">
                <h1>Welcome, {auth?.name}</h1>
                <div className="page-actions">
                  {isAdmin && (
                    <Link to="/admin" className="btn btn-primary">
                      Add car
                    </Link>
                  )}
                  {isAdmin && (
                    <Link to="/admin/motorcycles" className="btn btn-primary">
                      Add motorcycle
                    </Link>
                  )}
                  <Link to="/motorcycles" className="btn">
                    Motorcycles
                  </Link>
                  <Link to="/bookings" className="btn">
                    My bookings
                  </Link>
                  <button onClick={logout}>Logout</button>
                </div>
              </header>
              <CarPage />
            </div>
          ) : (
            <Navigate to="/login" replace />
          )
        }
      />

      <Route
        path="/bookings"
        element={
          isAuthenticated ? <BookingsPage /> : <Navigate to="/login" replace />
        }
      />
      <Route
        path="/motorcycles"
        element={
          isAuthenticated ? <MotorcyclePage /> : <Navigate to="/login" replace />
        }
      />
      <Route
        path="/admin/motorcycles"
        element={
          isAdmin ? <AdminMotorcyclePage /> : <Navigate to="/" replace />
        }
      />
      <Route
        path="/admin"
        element={isAdmin ? <AdminPage /> : <Navigate to="/" replace />}
      />

      <Route
        path="/login"
        element={isAuthenticated ? <Navigate to="/" replace /> : <LoginPage />}
      />
      <Route
        path="/register"
        element={
          isAuthenticated ? <Navigate to="/" replace /> : <RegisterPage />
        }
      />
    </Routes>
  );
}

export default App;
