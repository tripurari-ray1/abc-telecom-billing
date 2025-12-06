import React, { useEffect, useState } from 'react';
import { useInvoices } from '../hooks/useInvoices';
import { useUsers } from '../hooks/useUsers';
import '../styles/Dashboard.css';

/**
 * Dashboard page component.
 */
const Dashboard: React.FC = () => {
  const { invoices, loading: invoicesLoading } = useInvoices();
  const { users, loading: usersLoading } = useUsers();
  const [stats, setStats] = useState({
    totalInvoices: 0,
    totalUsers: 0,
    totalAmount: 0,
  });

  useEffect(() => {
    setStats({
      totalInvoices: invoices.length,
      totalUsers: users.length,
      totalAmount: invoices.reduce((sum, inv) => sum + (inv.totalAmount || 0), 0),
    });
  }, [invoices, users]);

  return (
    <div className="dashboard">
      <h1>Dashboard</h1>
      
      <div className="stats-grid">
        <div className="stat-card">
          <h3>Total Users</h3>
          <p className="stat-value">{stats.totalUsers}</p>
          {usersLoading && <p className="loading">Loading...</p>}
        </div>
        <div className="stat-card">
          <h3>Total Invoices</h3>
          <p className="stat-value">{stats.totalInvoices}</p>
          {invoicesLoading && <p className="loading">Loading...</p>}
        </div>
        <div className="stat-card">
          <h3>Total Amount</h3>
          <p className="stat-value">${stats.totalAmount.toFixed(2)}</p>
        </div>
      </div>

      <div className="content-section">
        <h2>Recent Invoices</h2>
        {invoicesLoading ? (
          <p>Loading invoices...</p>
        ) : invoices.length > 0 ? (
          <table className="data-table">
            <thead>
              <tr>
                <th>Invoice Number</th>
                <th>Account Number</th>
                <th>Amount</th>
                <th>Status</th>
                <th>Due Date</th>
              </tr>
            </thead>
            <tbody>
              {invoices.slice(0, 5).map((invoice) => (
                <tr key={invoice.id}>
                  <td>{invoice.invoiceNumber}</td>
                  <td>{invoice.accountNumber}</td>
                  <td>${invoice.totalAmount?.toFixed(2) || '0.00'}</td>
                  <td><span className={`badge badge-${invoice.status?.toLowerCase()}`}>{invoice.status}</span></td>
                  <td>{invoice.dueDate}</td>
                </tr>
              ))}
            </tbody>
          </table>
        ) : (
          <p>No invoices found</p>
        )}
      </div>
    </div>
  );
};

export default Dashboard;
