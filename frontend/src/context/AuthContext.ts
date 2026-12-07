import type { AuthResponse } from "../types/auth";
import { createContext } from "react";

export type AuthContextType = {
  auth: AuthResponse | null;
  isAuthenticated: boolean;
  isAdmin: boolean;
  loginUser: (response: AuthResponse) => void;
  logout: () => void;
};
export const AuthContext = createContext<AuthContextType | null>(null);
