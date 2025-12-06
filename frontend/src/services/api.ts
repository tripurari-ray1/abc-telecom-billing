import axios, { AxiosInstance } from 'axios';

const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api/v1';

const api: AxiosInstance = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Request interceptor
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Response interceptor
api.interceptors.response.use(
  (response) => response.data,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

/**
 * Auth service for authentication operations.
 */
export const authService = {
  login: (credentials: { username: string; password: string }) =>
    api.post('/auth/login', credentials),
  register: (data: any) =>
    api.post('/auth/register', data),
  validateToken: (token: string) =>
    api.get('/auth/validate', { headers: { Authorization: `Bearer ${token}` } }),
};

/**
 * User service for user operations.
 */
export const userService = {
  getAll: () => api.get('/users'),
  getById: (id: number) => api.get(`/users/${id}`),
  update: (id: number, data: any) => api.put(`/users/${id}`, data),
  delete: (id: number) => api.delete(`/users/${id}`),
};

/**
 * Customer service for customer operations.
 */
export const customerService = {
  getAll: () => api.get('/customers'),
  getById: (id: number) => api.get(`/customers/${id}`),
  create: (data: any) => api.post('/customers', data),
  update: (id: number, data: any) => api.put(`/customers/${id}`, data),
};

/**
 * Invoice service for invoice operations.
 */
export const invoiceService = {
  getByCustomer: (customerId: number) =>
    api.get(`/invoices/customer/${customerId}`),
  getById: (id: number) => api.get(`/invoices/${id}`),
  getOverdue: () => api.get('/invoices/overdue'),
};

/**
 * Payment service for payment operations.
 */
export const paymentService = {
  create: (data: any) => api.post('/payments', data),
  getByCustomer: (customerId: number) =>
    api.get(`/payments/customer/${customerId}`),
  process: (id: number) => api.put(`/payments/${id}/process`),
};

/**
 * Usage service for usage record operations.
 */
export const usageService = {
  record: (data: any) => api.post('/usage', data),
  getByService: (serviceId: number) =>
    api.get(`/usage/service/${serviceId}`),
};

export default api;
