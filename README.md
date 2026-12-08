# Personal Expense Tracker

A full-stack expense tracking application with a beautiful dark theme UI.

## Features

✅ **User Registration** - Create new user accounts
✅ **User Login** - Secure authentication with JWT tokens
✅ **Add Expense** - Track your spending with detailed information
✅ **Dashboard** - View expense statistics and category breakdowns
✅ **Update Expense** - Edit existing expenses
✅ **Delete Expense** - Remove expenses you no longer need
✅ **Dark Theme** - Easy on the eyes with a modern dark UI

## Pre-configured User

The application comes with a pre-configured user:
- **Username:** Kirthish
- **Email:** kirthishshetty@gmail.com
- **Password:** Kir@9560

## Tech Stack

### Backend
- Node.js
- Express.js
- JWT for authentication
- bcryptjs for password hashing
- In-memory data storage

### Frontend
- React 18
- React Router for navigation
- Axios for API calls
- Modern CSS with dark theme

## Installation

1. Install dependencies for both server and client:
```bash
npm run install-all
```

## Running the Application

### Option 1: Run both server and client separately

**Terminal 1 - Start the backend server:**
```bash
npm start
```
Server will run on http://localhost:5000

**Terminal 2 - Start the React client:**
```bash
npm run client
```
Client will run on http://localhost:3000

### Option 2: Development mode with auto-restart

**Terminal 1 - Backend with nodemon:**
```bash
npm run dev
```

**Terminal 2 - Frontend:**
```bash
npm run client
```

## Usage

1. Open your browser and go to http://localhost:3000
2. Login with the pre-configured credentials or register a new account
3. Add your expenses with title, amount, category, date, and description
4. View your expenses on the dashboard with statistics
5. Edit or delete expenses as needed

## API Endpoints

### Authentication
- `POST /api/register` - Register a new user
- `POST /api/login` - Login user

### Expenses (Protected Routes)
- `GET /api/expenses` - Get all expenses for logged-in user
- `POST /api/expenses` - Add new expense
- `PUT /api/expenses/:id` - Update expense
- `DELETE /api/expenses/:id` - Delete expense
- `GET /api/dashboard/stats` - Get dashboard statistics

## Test Cases

All the following test cases are supported:

1. ✅ **Registration of User** - Register page with form validation
2. ✅ **Login with Credentials** - Login page with pre-configured user
3. ✅ **Add an Expense** - Add expense page with all required fields
4. ✅ **Check dashboard for expense** - Dashboard showing statistics and recent expenses
5. ✅ **Update Expense** - Edit functionality in expense list

## Project Structure

```
expense-tracker/
├── server/
│   └── index.js          # Express backend server
├── client/
│   ├── public/
│   │   └── index.html
│   └── src/
│       ├── components/
│       │   ├── Login.js
│       │   ├── Register.js
│       │   ├── Dashboard.js
│       │   ├── AddExpense.js
│       │   └── ExpenseList.js
│       ├── App.js
│       ├── App.css
│       ├── index.js
│       └── index.css
├── package.json
└── README.md
```

## Notes

- This application uses in-memory storage, so data will be lost when the server restarts
- For production use, integrate a real database (MongoDB, PostgreSQL, etc.)
- Change the JWT_SECRET in production
- The dark theme is fully responsive and works on all devices

## Future Enhancements

- Database integration (MongoDB/PostgreSQL)
- Export expenses to CSV/PDF
- Budget setting and alerts
- Charts and graphs for visualization
- Multi-currency support
- Receipt upload functionality

Enjoy tracking your expenses! 💰
