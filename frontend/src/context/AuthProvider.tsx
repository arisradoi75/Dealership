import { useState, type ReactNode } from "react";
import type { AuthResponse } from "../types/auth";
import { AuthContext } from "./AuthContext";
import { isAdminToken } from "../utils/jwt";

const STORAGE_KEY = "auth";

export function AuthProvider({ children }: { children: ReactNode }) {
  const [auth, setAuth] = useState<AuthResponse | null>(() => {
    const saved = localStorage.getItem(STORAGE_KEY);
    return saved ? JSON.parse(saved) : null;
  });

  function loginUser(response: AuthResponse) {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(response));
    setAuth(response);
  }

  function logout() {
    localStorage.removeItem(STORAGE_KEY);
    setAuth(null);
  }

  return (
    <AuthContext.Provider
      value={{
        auth,
        isAuthenticated: auth !== null,
        isAdmin: auth !== null && isAdminToken(auth.accessToken),
        loginUser,
        logout,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}
