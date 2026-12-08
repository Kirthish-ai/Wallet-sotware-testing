const express = require('express');
const cors = require('cors');
const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const { v4: uuidv4 } = require('uuid');

const app = express();
const PORT = 5001;
const JWT_SECRET = 'your-secret-key-change-in-production';

// Middleware
app.use(cors());
app.use(express.json());

// In-memory database (replace with real database in production)
const users = [
  {
    id: uuidv4(),
    username: 'Kirthish',
    email: 'kirthishshetty@gmail.com',
    password: bcrypt.hashSync('Kir@9560', 10)
  }
];

const expenses = [];

// Authentication middleware
const authenticateToken = (req, res, next) => {
  const authHeader = req.headers['authorization'];
  const token = authHeader && authHeader.split(' ')[1];

  if (!token) {
    return res.status(401).json({ message: 'Access token required' });
  }

  jwt.verify(token, JWT_SECRET, (err, user) => {
    if (err) {
      return res.status(403).json({ message: 'Invalid or expired token' });
    }
    req.user = user;
    next();
  });
};

// Routes

// User Registration
app.post('/api/register', async (req, res) => {
  try {
    const { username, email, password } = req.body;

    // Validation
    if (!username || !email || !password) {
      return res.status(400).json({ message: 'All fields are required' });
    }

    // Check if user already exists
    const existingUser = users.find(u => u.email === email || u.username === username);
    if (existingUser) {
      return res.status(400).json({ message: 'User already exists' });
    }

    // Hash password
    const hashedPassword = await bcrypt.hash(password, 10);

    // Create new user
    const newUser = {
      id: uuidv4(),
      username,
      email,
      password: hashedPassword
    };

    users.push(newUser);

    res.status(201).json({ 
      message: 'User registered successfully',
      user: { id: newUser.id, username: newUser.username, email: newUser.email }
    });
  } catch (error) {
    res.status(500).json({ message: 'Server error', error: error.message });
  }
});

// User Login
app.post('/api/login', async (req, res) => {
  try {
    const { email, password } = req.body;

    // Validation
    if (!email || !password) {
      return res.status(400).json({ message: 'Email and password are required' });
    }

    // Find user
    const user = users.find(u => u.email === email);
    if (!user) {
      return res.status(401).json({ message: 'Invalid credentials' });
    }

    // Check password
    const isPasswordValid = await bcrypt.compare(password, user.password);
    if (!isPasswordValid) {
      return res.status(401).json({ message: 'Invalid credentials' });
    }

    // Generate JWT token
    const token = jwt.sign(
      { id: user.id, username: user.username, email: user.email },
      JWT_SECRET,
      { expiresIn: '24h' }
    );

    res.json({
      message: 'Login successful',
      token,
      user: { id: user.id, username: user.username, email: user.email }
    });
  } catch (error) {
    res.status(500).json({ message: 'Server error', error: error.message });
  }
});

// Get all expenses for logged-in user
app.get('/api/expenses', authenticateToken, (req, res) => {
  try {
    const userExpenses = expenses.filter(e => e.userId === req.user.id);
    res.json(userExpenses);
  } catch (error) {
    res.status(500).json({ message: 'Server error', error: error.message });
  }
});

// Add new expense
app.post('/api/expenses', authenticateToken, (req, res) => {
  try {
    const { title, amount, category, date, description } = req.body;

    if (!title || !amount || !category || !date) {
      return res.status(400).json({ message: 'Title, amount, category, and date are required' });
    }

    const newExpense = {
      id: uuidv4(),
      userId: req.user.id,
      title,
      amount: parseFloat(amount),
      category,
      date,
      description: description || '',
      createdAt: new Date().toISOString()
    };

    expenses.push(newExpense);
    res.status(201).json({ message: 'Expense added successfully', expense: newExpense });
  } catch (error) {
    res.status(500).json({ message: 'Server error', error: error.message });
  }
});

// Update expense
app.put('/api/expenses/:id', authenticateToken, (req, res) => {
  try {
    const { id } = req.params;
    const { title, amount, category, date, description } = req.body;

    const expenseIndex = expenses.findIndex(e => e.id === id && e.userId === req.user.id);
    
    if (expenseIndex === -1) {
      return res.status(404).json({ message: 'Expense not found' });
    }

    // Update expense
    expenses[expenseIndex] = {
      ...expenses[expenseIndex],
      title: title || expenses[expenseIndex].title,
      amount: amount ? parseFloat(amount) : expenses[expenseIndex].amount,
      category: category || expenses[expenseIndex].category,
      date: date || expenses[expenseIndex].date,
      description: description !== undefined ? description : expenses[expenseIndex].description,
      updatedAt: new Date().toISOString()
    };

    res.json({ message: 'Expense updated successfully', expense: expenses[expenseIndex] });
  } catch (error) {
    res.status(500).json({ message: 'Server error', error: error.message });
  }
});

// Delete expense
app.delete('/api/expenses/:id', authenticateToken, (req, res) => {
  try {
    const { id } = req.params;
    const expenseIndex = expenses.findIndex(e => e.id === id && e.userId === req.user.id);
    
    if (expenseIndex === -1) {
      return res.status(404).json({ message: 'Expense not found' });
    }

    expenses.splice(expenseIndex, 1);
    res.json({ message: 'Expense deleted successfully' });
  } catch (error) {
    res.status(500).json({ message: 'Server error', error: error.message });
  }
});

// Dashboard stats
app.get('/api/dashboard/stats', authenticateToken, (req, res) => {
  try {
    const userExpenses = expenses.filter(e => e.userId === req.user.id);
    
    const totalExpenses = userExpenses.reduce((sum, e) => sum + e.amount, 0);
    const expenseCount = userExpenses.length;
    
    // Category breakdown
    const categoryBreakdown = userExpenses.reduce((acc, e) => {
      acc[e.category] = (acc[e.category] || 0) + e.amount;
      return acc;
    }, {});

    res.json({
      totalExpenses,
      expenseCount,
      categoryBreakdown,
      recentExpenses: userExpenses.slice(-5).reverse()
    });
  } catch (error) {
    res.status(500).json({ message: 'Server error', error: error.message });
  }
});

app.listen(PORT, () => {
  console.log(`Server is running on http://localhost:${PORT}`);
  console.log(`\nPre-configured user:`);
  console.log(`Username: Kirthish`);
  console.log(`Email: kirthishshetty@gmail.com`);
  console.log(`Password: Kir@9560`);
});
