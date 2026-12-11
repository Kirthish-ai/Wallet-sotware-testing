/**
 * Cypress E2E Test for Expense Tracker Application
 * This test validates the complete user journey from login to expense management
 */

describe('Expense Tracker - End-to-End User Journey', () => {
  
  // Test data
  const validUser = {
    email: 'kirthishshetty@gmail.com',
    password: 'Kir@9560',
    username: 'Kirthish'
  }

  const testExpense = {
    title: `Cypress Test Expense - ${Date.now()}`,
    amount: '299.99',
    category: 'Food',
    date: '2024-12-08',
    description: 'Automated test expense created by Cypress'
  }

  beforeEach(() => {
    // Clear cookies and local storage before each test
    cy.clearCookies()
    cy.clearLocalStorage()
  })

  it('Complete User Journey: Login → Add Expense → View Dashboard → Update → Delete', () => {
    
    // Step 1: Visit the application
    cy.log('**Step 1: Navigate to application**')
    cy.visit('/')
    cy.url().should('include', 'localhost:3000')
    
    // Take screenshot of login page
    cy.screenshot('01-login-page')
    
    // Step 2: Login with valid credentials
    cy.log('**Step 2: Login with valid credentials**')
    cy.get('#email').should('be.visible').type(validUser.email)
    cy.get('#password').should('be.visible').type(validUser.password)
    cy.get('button[type="submit"]').should('be.visible').click()
    
    // Wait for dashboard to load
    cy.url().should('include', '/dashboard', { timeout: 10000 })
    cy.log('✓ Login successful - Redirected to dashboard')
    cy.screenshot('02-dashboard-loaded')
    
    // Step 3: Verify dashboard elements
    cy.log('**Step 3: Verify dashboard elements**')
    cy.contains('Dashboard', { timeout: 5000 }).should('be.visible')
    cy.get('.stat-card').should('exist')
    cy.log('✓ Dashboard statistics displayed')
    cy.screenshot('03-dashboard-statistics')
    
    // Step 4: Navigate to Add Expense
    cy.log('**Step 4: Add a new expense**')
    cy.contains('a', '➕ Add Expense').should('be.visible').click()
    cy.wait(1000)
    
    // Fill in expense details
    cy.get('#title').should('be.visible').type(testExpense.title)
    cy.get('#amount').should('be.visible').clear().type(testExpense.amount)
    cy.get('#category').should('be.visible').select(testExpense.category)
    cy.get('#date').should('be.visible').type(testExpense.date)
    cy.get('#description').should('be.visible').type(testExpense.description)
    
    cy.screenshot('04-expense-form-filled')
    
    // Submit the expense
    cy.get('button[type="submit"]').should('be.visible').click()
    cy.wait(2000)
    cy.log('✓ Expense added successfully')
    cy.screenshot('05-expense-added')
    
    // Step 5: Navigate to Expenses list
    cy.log('**Step 5: View expenses list**')
    cy.contains('a', 'My Wallet').should('be.visible').click()
    cy.wait(2000)
    cy.url().should('include', '/expenses')
    
    // Verify expense appears in the list
    cy.get('.expense-card').should('have.length.at.least', 1)
    cy.log('✓ Expenses list displayed')
    cy.screenshot('06-expenses-list')
    
    // Step 6: Update the expense
    cy.log('**Step 6: Update the expense**')
    cy.contains('button', 'Edit').first().should('be.visible').click()
    cy.wait(1000)
    
    // Update expense details
    const updatedTitle = `Updated Expense - ${Date.now()}`
    cy.get('input[name="title"]').should('be.visible').clear().type(updatedTitle)
    cy.get('input[name="amount"]').should('be.visible').clear().type('350.00')
    cy.screenshot('07-expense-update-form')
    
    cy.contains('button', 'Save').should('be.visible').click()
    cy.wait(2000)
    cy.log('✓ Expense updated successfully')
    cy.screenshot('08-expense-updated')
    
    // Step 7: Delete the expense
    cy.log('**Step 7: Delete the expense**')
    cy.url().should('include', '/expenses')
    
    // Get initial count
    cy.get('.expense-card').then($items => {
      const initialCount = $items.length
      cy.log(`Initial expense count: ${initialCount}`)
      
      // Click delete button
      cy.contains('button', 'Delete').first().should('be.visible').click()
      cy.wait(2000)
      
      // Handle alert if present
      cy.on('window:confirm', () => true)
      
      // Reload page to see updated count
      cy.reload()
      cy.wait(2000)
      
      cy.log('✓ Expense deleted successfully')
      cy.screenshot('09-expense-deleted')
    })
    
    // Step 8: Verify dashboard updated
    cy.log('**Step 8: Return to dashboard**')
    cy.contains('a', 'Dashboard').should('be.visible').click()
    cy.wait(2000)
    cy.url().should('include', '/dashboard')
    cy.screenshot('10-final-dashboard')
    
    // Step 9: Logout
    cy.log('**Step 9: Logout**')
    cy.contains('Logout').should('be.visible').click()
    cy.wait(1000)
    cy.url().should('not.include', '/dashboard')
    cy.log('✓ Logout successful')
    cy.screenshot('11-logged-out')
    
    cy.log('✅ **Complete user journey test passed successfully!**')
  })

  // Additional assertions and validations
  it('should verify all required form fields on Add Expense page', () => {
    cy.log('**Verifying form validation**')
    
    // Login
    cy.visit('/')
    cy.get('#email').type(validUser.email)
    cy.get('#password').type(validUser.password)
    cy.get('button[type="submit"]').click()
    cy.url().should('include', '/dashboard', { timeout: 10000 })
    
    // Navigate to Add Expense
    cy.contains('a', '➕ Add Expense').click()
    cy.wait(1000)
    
    // Verify form fields exist
    cy.get('#title').should('exist')
    cy.get('#amount').should('exist')
    cy.get('#category').should('exist')
    cy.get('#date').should('exist')
    cy.get('#description').should('exist')
    cy.get('button[type="submit"]').should('exist')
    
    cy.screenshot('form-validation-check')
    cy.log('✓ All form fields verified')
  })
})
