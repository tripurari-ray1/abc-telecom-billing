import React from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../hooks/useAuth';
import '../styles/Layout.css';

/**
 * Application layout with header and navigation.
 */
const AppLayout: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const navigate = useNavigate();
  const { user, logout } = useAuth();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <div className="app-layout">
      <header className="app-header">
        <div className="header-content">
          <h1>ABC Telecom Billing System</h1>
          <div className="user-info">
            <span>Welcome, {user?.username || 'User'}</span>
            <button onClick={handleLogout} className="btn-logout">
              Logout
            </button>
          </div>
        </div>
      </header>
      <nav className="app-nav">
        <ul>
          <li><a href="/dashboard">Dashboard</a></li>
          <li><a href="/invoices">Invoices</a></li>
          <li><a href="/payments">Payments</a></li>
          <li><a href="/customers">Customers</a></li>
        </ul>
      </nav>
      <main className="app-main">
        {children}
      </main>
      <footer className="app-footer">
        <p>&copy; 2024 ABC Telecom. All rights reserved.</p>
      </footer>
    </div>
  );
};

export default AppLayout;
