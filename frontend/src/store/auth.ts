import { create } from 'zustand';

interface AuthState {
  user: any;
  token: string | null;
  isAuthenticated: boolean;
  login: (userData: any) => void;
  logout: () => void;
  setIsAuthenticated: (value: boolean) => void;
}

/**
 * Zustand store for authentication state.
 */
export const authStore = create<AuthState>((set) => ({
  user: null,
  token: null,
  isAuthenticated: false,
  login: (userData) =>
    set({
      user: userData,
      token: userData.token,
      isAuthenticated: true,
    }),
  logout: () =>
    set({
      user: null,
      token: null,
      isAuthenticated: false,
    }),
  setIsAuthenticated: (value) =>
    set({
      isAuthenticated: value,
    }),
}));
