import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import axios from '../config/axios';

function Dashboard({ user, onLogout }) {
  const [stats, setStats] = useState({
    totalExpenses: 0,
    expenseCount: 0,
    categoryBreakdown: {},
    recentExpenses: []
  });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardStats();
  }, []);

  const fetchDashboardStats = async () => {
    try {
      const token = localStorage.getItem('token');
      const response = await axios.get('/api/dashboard/stats', {
        headers: { Authorization: `Bearer ${token}` }
      });
      setStats(response.data);
    } catch (error) {
      console.error('Error fetching dashboard stats:', error);
    } finally {
      setLoading(false);
    }
  };

  const formatCurrency = (amount) => {
    return new Intl.NumberFormat('en-IN', {
      style: 'currency',
      currency: 'INR',
      minimumFractionDigits: 2
    }).format(amount);
  };

  return (
    <div className="dashboard-container">
      <aside className="sidebar">
        <div className="sidebar-brand">
          <div className="wallet-logo">
            <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M21 8V6C21 4.89543 20.1046 4 19 4H5C3.89543 4 3 4.89543 3 6V18C3 19.1046 3.89543 20 5 20H19C20.1046 20 21 19.1046 21 18V16" 
                    stroke="#8b0000" strokeWidth="2.5" strokeLinecap="round" strokeLinejoin="round"/>
              <path d="M17 8H23V16H17C15.8954 16 15 15.1046 15 14V10C15 8.89543 15.8954 8 17 8Z" 
                    fill="#8b0000" stroke="#8b0000" strokeWidth="2" strokeLinejoin="round"/>
              <circle cx="17.5" cy="12" r="1.5" fill="#ffffff"/>
              <path d="M3 8H15" stroke="#8b0000" strokeWidth="2" strokeLinecap="round"/>
            </svg>
          </div>
          <span>Wallet</span>
        </div>
        <nav className="sidebar-nav">
          <Link to="/dashboard" className="sidebar-link active">Dashboard</Link>
          <Link to="/expenses" className="sidebar-link">My Wallet</Link>
          <Link to="/add-expense" className="sidebar-link">Transactions</Link>
        </nav>
      </aside>
      
      <div className="main-content">
        <nav className="navbar">
          <div className="navbar-brand">Welcome back, {user?.username}</div>
          <div className="navbar-user">
            <button onClick={onLogout} className="btn-logout">Logout</button>
          </div>
        </nav>

        <div className="dashboard-content">
          <div className="dashboard-header">
            <h1 className="dashboard-title">Dashboard</h1>
          </div>

        {loading ? (
          <div className="no-data">Loading dashboard...</div>
        ) : (
          <>
            <div className="stats-grid">
              <div className="stat-card">
                <div className="stat-label">Total Expenses</div>
                <div className="stat-value">{formatCurrency(stats.totalExpenses)}</div>
              </div>
              <div className="stat-card">
                <div className="stat-label">Number of Expenses</div>
                <div className="stat-value">{stats.expenseCount}</div>
              </div>
              <div className="stat-card">
                <div className="stat-label">Average Expense</div>
                <div className="stat-value">
                  {stats.expenseCount > 0 
                    ? formatCurrency(stats.totalExpenses / stats.expenseCount)
                    : '₹0.00'}
                </div>
              </div>
            </div>

            <div className="quick-actions">
              <Link to="/add-expense" className="action-btn">
                ➕ Add Expense
              </Link>
              <Link to="/expenses" className="action-btn">
                📋 View All Expenses
              </Link>
            </div>

            {Object.keys(stats.categoryBreakdown).length > 0 && (
              <div className="recent-expenses">
                <h2 className="section-title">Category Breakdown</h2>
                {Object.entries(stats.categoryBreakdown).map(([category, amount]) => (
                  <div key={category} className="expense-item">
                    <div className="expense-info">
                      <h3>{category}</h3>
                    </div>
                    <div className="expense-amount">{formatCurrency(amount)}</div>
                  </div>
                ))}
              </div>
            )}

            <div className="recent-expenses">
              <h2 className="section-title">Recent Expenses</h2>
              {stats.recentExpenses.length === 0 ? (
                <div className="no-data">
                  No expenses yet. Start by adding your first expense!
                </div>
              ) : (
                stats.recentExpenses.map((expense) => (
                  <div key={expense.id} className="expense-item">
                    <div className="expense-info">
                      <h3>{expense.title}</h3>
                      <div className="expense-category">{expense.category} • {new Date(expense.date).toLocaleDateString()}</div>
                    </div>
                    <div className="expense-amount">{formatCurrency(expense.amount)}</div>
                  </div>
                ))
              )}
            </div>
          </>
        )}
      </div>
    </div>
    </div>
  );
}

export default Dashboard;
