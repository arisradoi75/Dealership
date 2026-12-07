import { useState, type FormEvent } from "react";
import { login } from "../api/authApi";
import { useAuth } from "../context/useAuth";
import { Link } from "react-router";

export function LoginPage() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const canSubmit = email.trim() !== "" && password.trim() !== "";
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);
  const { loginUser } = useAuth();

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!canSubmit) return;
    setSubmitting(true);
    setError(null);
    try {
      const user = await login({ email: email.trim(), password });
      loginUser(user);
    } catch {
      setError("Login failed. Please check your credentials and try again.");
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <main className="auth-page">
      <form className="card auth-card" onSubmit={handleSubmit}>
        <h1>Login Page</h1>
        <label>
          Email:
          <input
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
        </label>

        <label>
          Password:
          <input
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
        </label>

        <button
          type="submit"
          className="btn-primary"
          disabled={!canSubmit || submitting}
        >
          {submitting ? "Logging in..." : "Login"}
        </button>

        {error && <p className="alert alert-error">{error}</p>}

        <div className="auth-switch">
          <p>Don't have an account? Create one!</p>
          <Link to="/register">Create account!</Link>
        </div>
      </form>
    </main>
  );
}
