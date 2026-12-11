// ***********************************************************
// Support file for Cypress E2E tests
// ***********************************************************

// Import commands
import './commands'

// Disable uncaught exception handling
Cypress.on('uncaught:exception', (err, runnable) => {
  // returning false here prevents Cypress from failing the test
  return false
})

// Before each test
beforeEach(() => {
  cy.log('Test started at: ' + new Date().toISOString())
})

// After each test
afterEach(() => {
  cy.log('Test completed at: ' + new Date().toISOString())
})
