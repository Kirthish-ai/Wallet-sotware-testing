import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import axios from '../config/axios';

function ExpenseList({ user, onLogout }) {
  const [expenses, setExpenses] = useState([]);
  const [loading, setLoading] = useState(true);
  const [editingId, setEditingId] = useState(null);
  const [editForm, setEditForm] = useState({});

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

  useEffect(() => {
    fetchExpenses();
  }, []);

  const fetchExpenses = async () => {
    try {
      const token = localStorage.getItem('token');
      const response = await axios.get('/api/expenses', {
        headers: { Authorization: `Bearer ${token}` }
      });
      setExpenses(response.data.sort((a, b) => new Date(b.date) - new Date(a.date)));
    } catch (error) {
      console.error('Error fetching expenses:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleEdit = (expense) => {
    setEditingId(expense.id);
    setEditForm({
      title: expense.title,
      amount: expense.amount,
      category: expense.category,
      date: expense.date,
      description: expense.description || ''
    });
  };

  const handleEditChange = (e) => {
    setEditForm({
      ...editForm,
      [e.target.name]: e.target.value
    });
  };

  const handleUpdate = async (id) => {
    try {
      const token = localStorage.getItem('token');
      await axios.put(`/api/expenses/${id}`, editForm, {
        headers: { Authorization: `Bearer ${token}` }
      });
      setEditingId(null);
      fetchExpenses();
    } catch (error) {
      console.error('Error updating expense:', error);
      alert('Failed to update expense');
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this expense?')) {
      try {
        const token = localStorage.getItem('token');
        await axios.delete(`/api/expenses/${id}`, {
          headers: { Authorization: `Bearer ${token}` }
        });
        fetchExpenses();
      } catch (error) {
        console.error('Error deleting expense:', error);
        alert('Failed to delete expense');
      }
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
          <Link to="/dashboard" className="sidebar-link">Dashboard</Link>
          <Link to="/expenses" className="sidebar-link active">My Wallet</Link>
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

      <div className="expense-list-container">
        <h1 className="section-title">All Expenses</h1>

        <div className="quick-actions">
          <Link to="/add-expense" className="action-btn">
            ➕ Add New Expense
          </Link>
          <Link to="/dashboard" className="action-btn">
            📊 Back to Dashboard
          </Link>
        </div>

        {loading ? (
          <div className="no-data">Loading expenses...</div>
        ) : expenses.length === 0 ? (
          <div className="no-data">
            No expenses found. Start by adding your first expense!
          </div>
        ) : (
          expenses.map((expense) => (
            <div key={expense.id} className="expense-card">
              {editingId === expense.id ? (
                <div className="edit-form">
                  <div className="form-group">
                    <label>Title</label>
                    <input
                      type="text"
                      name="title"
                      value={editForm.title}
                      onChange={handleEditChange}
                    />
                  </div>
                  <div className="form-group">
                    <label>Amount</label>
                    <input
                      type="number"
                      name="amount"
                      value={editForm.amount}
                      onChange={handleEditChange}
                      step="0.01"
                    />
                  </div>
                  <div className="form-group">
                    <label>Category</label>
                    <select
                      name="category"
                      value={editForm.category}
                      onChange={handleEditChange}
                    >
                      {categories.map(cat => (
                        <option key={cat} value={cat}>{cat}</option>
                      ))}
                    </select>
                  </div>
                  <div className="form-group">
                    <label>Date</label>
                    <input
                      type="date"
                      name="date"
                      value={editForm.date}
                      onChange={handleEditChange}
                    />
                  </div>
                  <div className="form-group">
                    <label>Description</label>
                    <textarea
                      name="description"
                      value={editForm.description}
                      onChange={handleEditChange}
                    />
                  </div>
                  <div className="form-actions">
                    <button
                      onClick={() => handleUpdate(expense.id)}
                      className="btn btn-save"
                    >
                      Save
                    </button>
                    <button
                      onClick={() => setEditingId(null)}
                      className="btn btn-cancel"
                    >
                      Cancel
                    </button>
                  </div>
                </div>
              ) : (
                <>
                  <div className="expense-header">
                    <div>
                      <h3 className="expense-title">{expense.title}</h3>
                      <div className="expense-date">
                        {new Date(expense.date).toLocaleDateString('en-US', {
                          year: 'numeric',
                          month: 'long',
                          day: 'numeric'
                        })}
                      </div>
                    </div>
                    <div className="expense-actions">
                      <button
                        onClick={() => handleEdit(expense)}
                        className="btn-small btn-edit"
                      >
                        ✏️ Edit
                      </button>
                      <button
                        onClick={() => handleDelete(expense.id)}
                        className="btn-small btn-delete"
                      >
                        🗑️ Delete
                      </button>
                    </div>
                  </div>
                  <div className="expense-details">
                    {expense.description && (
                      <div className="expense-description">{expense.description}</div>
                    )}
                    <div className="expense-meta">
                      <div className="meta-item">
                        <div className="meta-label">Category</div>
                        <div className="meta-value">{expense.category}</div>
                      </div>
                      <div className="meta-item">
                        <div className="meta-label">Amount</div>
                        <div className="meta-value" style={{ color: '#8b0000', fontSize: '1.5rem', fontWeight: '600' }}>
                          {formatCurrency(expense.amount)}
                        </div>
                      </div>
                    </div>
                  </div>
                </>
              )}
            </div>
          ))
        )}
      </div>
    </div>
    </div>
  );
}

export default ExpenseList;
