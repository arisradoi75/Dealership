import { useState, type FormEvent } from "react";
import { register } from "../api/authApi";
import { useAuth } from "../context/useAuth";
import { Link } from "react-router";

export function RegisterPage() {
  const [name, setName] = useState("");
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const canSubmit =
    name.trim() !== "" &&
    username.trim() !== "" &&
    email.trim() !== "" &&
    password.trim() !== "";
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);
  const { loginUser } = useAuth();

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!canSubmit) return;
    setSubmitting(true);
    setError(null);
    try {
      const user = await register({
        name: name.trim(),
        username: username.trim(),
        email: email.trim(),
        password: password,
      });
      loginUser(user);
    } catch {
      setError("Registration failed. Please check your details and try again.");
    } finally {
      setSubmitting(false);
    }
  }
  return (
    <main className="auth-page">
      <form className="card auth-card" onSubmit={handleSubmit}>
        <h1>Register Page</h1>
        <label>
          Name:
          <input
            type="text"
            value={name}
            onChange={(e) => setName(e.target.value)}
          />
        </label>

        <label>
          Username:
          <input
            type="text"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
          />
        </label>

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
          {submitting ? "Registering..." : "Register"}
        </button>

        {error && <p className="alert alert-error">{error}</p>}

        <div className="auth-switch">
          <p>Already have an account , log in!</p>
          <Link to="/login">Log into an existing account!</Link>
        </div>
      </form>
    </main>
  );
}
