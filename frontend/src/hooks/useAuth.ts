import { useState, useEffect, useCallback } from 'react';
import { create } from 'zustand';
import { authStore } from '../store/auth';

/**
 * Custom hook for authentication.
 */
export const useAuth = () => {
  const { user, token, isAuthenticated, login, logout, setIsAuthenticated } = authStore();
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    // Check if user is already logged in
    const storedToken = localStorage.getItem('token');
    const storedUser = localStorage.getItem('user');

    if (storedToken && storedUser) {
      try {
        const userData = JSON.parse(storedUser);
        setIsAuthenticated(true);
      } catch (error) {
        console.error('Failed to parse stored user:', error);
        logout();
      }
    }
    setLoading(false);
  }, []);

  const handleLogin = useCallback((response: any) => {
    localStorage.setItem('token', response.token);
    localStorage.setItem('user', JSON.stringify(response));
    login(response);
  }, [login]);

  const handleLogout = useCallback(() => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    logout();
  }, [logout]);

  return {
    user,
    token,
    isAuthenticated,
    loading,
    login: handleLogin,
    logout: handleLogout,
  };
};
