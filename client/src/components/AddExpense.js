import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import axios from '../config/axios';

function AddExpense({ user, onLogout }) {
  const [formData, setFormData] = useState({
    title: '',
    amount: '',
    category: 'Food',
    date: new Date().toISOString().split('T')[0],
    description: ''
  });
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const categories = [
    'Food',
    'Transportation',
    'Shopping',
    'Entertainment',
    'Bills',
    'Healthcare',
    'Education',
    'Other'
  ];

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
    setError('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    setSuccess('');

    try {
      const token = localStorage.getItem('token');
      await axios.post('/api/expenses', formData, {
        headers: { Authorization: `Bearer ${token}` }
      });
      
      setSuccess('Expense added successfully!');
      setFormData({
        title: '',
        amount: '',
        category: 'Food',
        date: new Date().toISOString().split('T')[0],
        description: ''
      });

      setTimeout(() => {
        navigate('/expenses');
      }, 1500);
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to add expense. Please try again.');
    } finally {
      setLoading(false);
    }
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
          <Link to="/dashboard" className="sidebar-link">Dashboard</Link>
          <Link to="/expenses" className="sidebar-link">My Wallet</Link>
          <Link to="/add-expense" className="sidebar-link active">Transactions</Link>
        </nav>
      </aside>
      
      <div className="main-content">
        <nav className="navbar">
          <div className="navbar-brand">Welcome back, {user?.username}</div>
          <div className="navbar-user">
            <button onClick={onLogout} className="btn-logout">Logout</button>
          </div>
        </nav>

      <div className="form-container">
        <div className="form-card">
          <h1 className="auth-title">Add New Expense</h1>
          <p className="auth-subtitle">Track your spending</p>

          {error && <div className="error-message">{error}</div>}
          {success && <div className="success-message">{success}</div>}

          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label htmlFor="title">Title</label>
              <input
                type="text"
                id="title"
                name="title"
                value={formData.title}
                onChange={handleChange}
                required
                placeholder="e.g., Grocery Shopping"
              />
            </div>

            <div className="form-group">
              <label htmlFor="amount">Amount (₹)</label>
              <input
                type="number"
                id="amount"
                name="amount"
                value={formData.amount}
                onChange={handleChange}
                required
                step="0.01"
                min="0"
                placeholder="0.00"
              />
            </div>

            <div className="form-group">
              <label htmlFor="category">Category</label>
              <select
                id="category"
                name="category"
                value={formData.category}
                onChange={handleChange}
                required
              >
                {categories.map(cat => (
                  <option key={cat} value={cat}>{cat}</option>
                ))}
              </select>
            </div>

            <div className="form-group">
              <label htmlFor="date">Date</label>
              <input
                type="date"
                id="date"
                name="date"
                value={formData.date}
                onChange={handleChange}
                required
              />
            </div>

            <div className="form-group">
              <label htmlFor="description">Description (Optional)</label>
              <textarea
                id="description"
                name="description"
                value={formData.description}
                onChange={handleChange}
                placeholder="Add any additional notes..."
              />
            </div>

            <button type="submit" className="btn" disabled={loading}>
              {loading ? 'Adding Expense...' : 'Add Expense'}
            </button>

            <Link to="/dashboard" className="btn btn-secondary">
              Back to Dashboard
            </Link>
          </form>
        </div>
      </div>
    </div>
    </div>
  );
}

export default AddExpense;
