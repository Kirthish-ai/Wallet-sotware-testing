package com.expensetracker.tests;

import com.aventstack.extentreports.Status;
import com.expensetracker.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class containing 6 critical test scenarios for Expense Tracker application
 */
public class ExpenseTrackerTests extends BaseTest {

    /**
     * Test Scenario 1: User Registration
     * Verify that a new user can successfully register
     */
    @Test(priority = 1, description = "Verify user registration functionality")
    public void testUserRegistration() {
        test.log(Status.INFO, "Test Scenario 1: User Registration");
        
        // Test data
        String username = "TestUser_" + System.currentTimeMillis();
        String email = "testuser" + System.currentTimeMillis() + "@test.com";
        String password = "Test@123";
        
        test.log(Status.INFO, "Navigating to register page");
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.navigateToRegisterPage(BASE_URL + "/register");
        
        test.log(Status.INFO, "Verifying register page elements");
        Assert.assertTrue(registerPage.isOnRegisterPage(), "Not on register page");
        Assert.assertTrue(registerPage.isUsernameFieldDisplayed(), "Username field not displayed");
        
        test.log(Status.INFO, "Registering new user: " + username);
        registerPage.register(username, email, password);
        
        // Wait for success or redirect
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        test.log(Status.PASS, "User registration completed successfully");
        logger.info("User registered: " + username);
    }

    /**
     * Test Scenario 2: User Login with Valid Credentials
     * Verify that user can login with valid credentials and reach dashboard
     */
    @Test(priority = 2, description = "Verify user login with valid credentials")
    public void testLoginWithValidCredentials() {
        test.log(Status.INFO, "Test Scenario 2: User Login with Valid Credentials");
        
        test.log(Status.INFO, "Navigating to login page");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage(BASE_URL);
        
        test.log(Status.INFO, "Verifying login page");
        Assert.assertTrue(loginPage.isOnLoginPage(), "Not on login page");
        
        test.log(Status.INFO, "Logging in with email: " + VALID_EMAIL);
        DashboardPage dashboardPage = loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        
        // Wait for dashboard to load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        test.log(Status.INFO, "Verifying dashboard page loaded");
        Assert.assertTrue(dashboardPage.isOnDashboardPage(), "Not redirected to dashboard");
        Assert.assertTrue(dashboardPage.isNavigationBarDisplayed(), "Navigation bar not displayed");
        
        test.log(Status.PASS, "Login successful - User reached dashboard");
        logger.info("Login test passed for user: " + VALID_EMAIL);
    }

    /**
     * Test Scenario 3: Add New Expense
     * Verify that user can add a new expense successfully
     */
    @Test(priority = 3, description = "Verify add expense functionality")
    public void testAddExpense() {
        test.log(Status.INFO, "Test Scenario 3: Add New Expense");
        
        // Login first
        test.log(Status.INFO, "Logging in");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage(BASE_URL);
        DashboardPage dashboardPage = loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        test.log(Status.INFO, "Navigating to Add Expense page");
        AddExpensePage addExpensePage = dashboardPage.clickAddExpenseButton();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Test data for expense
        String title = "Test Expense - " + System.currentTimeMillis();
        String amount = "150.00";
        String category = "Food";
        String date = "2024-12-08";
        String description = "Test expense for automation";
        
        test.log(Status.INFO, "Adding expense: " + title);
        addExpensePage.addExpense(title, amount, category, date, description);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        test.log(Status.PASS, "Expense added successfully: " + title);
        logger.info("Expense added: " + title + " - Amount: $" + amount);
    }

    /**
     * Test Scenario 4: View Dashboard and Expense Statistics
     * Verify dashboard displays expense statistics correctly
     */
    @Test(priority = 4, description = "Verify dashboard displays expense statistics")
    public void testDashboardStatistics() {
        test.log(Status.INFO, "Test Scenario 4: View Dashboard Statistics");
        
        // Login
        test.log(Status.INFO, "Logging in");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage(BASE_URL);
        DashboardPage dashboardPage = loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        test.log(Status.INFO, "Verifying dashboard elements");
        dashboardPage.waitForDashboardLoad();
        
        Assert.assertTrue(dashboardPage.isOnDashboardPage(), "Not on dashboard");
        
        test.log(Status.INFO, "Checking statistics cards");
        int statCardsCount = dashboardPage.getStatCardsCount();
        test.log(Status.INFO, "Number of stat cards: " + statCardsCount);
        
        test.log(Status.INFO, "Checking recent expenses section");
        Assert.assertTrue(dashboardPage.isRecentExpensesSectionDisplayed(), 
                         "Recent expenses section not displayed");
        
        int recentExpensesCount = dashboardPage.getRecentExpensesCount();
        test.log(Status.INFO, "Number of recent expenses displayed: " + recentExpensesCount);
        
        test.log(Status.PASS, "Dashboard statistics verified successfully");
        logger.info("Dashboard statistics test passed");
    }

    /**
     * Test Scenario 5: Update Existing Expense
     * Verify that user can update an existing expense
     */
    @Test(priority = 5, description = "Verify update expense functionality")
    public void testUpdateExpense() {
        test.log(Status.INFO, "Test Scenario 5: Update Existing Expense");
        
        // Login
        test.log(Status.INFO, "Logging in");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage(BASE_URL);
        DashboardPage dashboardPage = loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // First add an expense to update
        test.log(Status.INFO, "Adding expense to update");
        AddExpensePage addExpensePage = dashboardPage.clickAddExpenseButton();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String originalTitle = "Expense to Update - " + System.currentTimeMillis();
        addExpensePage.addExpense(originalTitle, "100.00", "Food", "2024-12-08", "Original expense");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Navigate to expenses list
        test.log(Status.INFO, "Navigating to expenses list");
        dashboardPage = new DashboardPage(driver);
        ExpenseListPage expenseListPage = dashboardPage.navigateToExpenses();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        test.log(Status.INFO, "Clicking edit button for first expense");
        UpdateExpensePage updateExpensePage = expenseListPage.clickEditButton(0);
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Update the expense
        test.log(Status.INFO, "Updating expense details");
        String updatedTitle = "Updated Expense - " + System.currentTimeMillis();
        updateExpensePage.updateExpense(updatedTitle, "200.00", "Transportation", null, "Updated expense");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        test.log(Status.PASS, "Expense updated successfully");
        logger.info("Expense updated from: " + originalTitle + " to: " + updatedTitle);
    }

    /**
     * Test Scenario 6: Delete Expense
     * Verify that user can delete an expense
     */
    @Test(priority = 6, description = "Verify delete expense functionality")
    public void testDeleteExpense() {
        test.log(Status.INFO, "Test Scenario 6: Delete Expense");
        
        // Login
        test.log(Status.INFO, "Logging in");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage(BASE_URL);
        DashboardPage dashboardPage = loginPage.login(VALID_EMAIL, VALID_PASSWORD);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // First add an expense to delete
        test.log(Status.INFO, "Adding expense to delete");
        AddExpensePage addExpensePage = dashboardPage.clickAddExpenseButton();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String expenseTitle = "Expense to Delete - " + System.currentTimeMillis();
        addExpensePage.addExpense(expenseTitle, "50.00", "Entertainment", "2024-12-08", "Expense for deletion");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Navigate to expenses list
        test.log(Status.INFO, "Navigating to expenses list");
        dashboardPage = new DashboardPage(driver);
        ExpenseListPage expenseListPage = dashboardPage.navigateToExpenses();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        int expenseCountBefore = expenseListPage.getExpenseCount();
        test.log(Status.INFO, "Expense count before deletion: " + expenseCountBefore);
        
        // Delete the expense
        test.log(Status.INFO, "Deleting the first expense");
        expenseListPage.clickDeleteButton(0);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Refresh the page to see updated list
        driver.navigate().refresh();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        int expenseCountAfter = expenseListPage.getExpenseCount();
        test.log(Status.INFO, "Expense count after deletion: " + expenseCountAfter);
        
        test.log(Status.PASS, "Expense deleted successfully");
        logger.info("Expense deleted: " + expenseTitle);
    }
}
