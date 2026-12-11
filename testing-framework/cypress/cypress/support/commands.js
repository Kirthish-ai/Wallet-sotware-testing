// ***********************************************
// Custom Cypress commands for Expense Tracker
// ***********************************************

/**
 * Custom command to login
 */
Cypress.Commands.add('login', (email, password) => {
  cy.visit('/')
  cy.get('#email').type(email)
  cy.get('#password').type(password)
  cy.get('button[type="submit"]').click()
  cy.url().should('include', '/dashboard', { timeout: 10000 })
})

/**
 * Custom command to add expense
 */
Cypress.Commands.add('addExpense', (expense) => {
  cy.contains('a', '➕ Add Expense').click()
  cy.wait(1000)
  cy.get('#title').type(expense.title)
  cy.get('#amount').clear().type(expense.amount)
  cy.get('#category').select(expense.category)
  cy.get('#date').type(expense.date)
  cy.get('#description').type(expense.description)
  cy.get('button[type="submit"]').click()
  cy.wait(2000)
})

/**
 * Custom command to logout
 */
Cypress.Commands.add('logout', () => {
  cy.contains('Logout').click()
  cy.wait(1000)
})
