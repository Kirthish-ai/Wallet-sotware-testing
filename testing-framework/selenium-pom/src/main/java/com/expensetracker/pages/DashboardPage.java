package com.expensetracker.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

/**
 * Page Object Model for Dashboard Page
 */
public class DashboardPage extends BasePage {

    @FindBy(css = "h1.dashboard-title")
    private WebElement dashboardTitle;

    @FindBy(css = "a.action-btn")
    private WebElement addExpenseButton;

    @FindBy(css = ".stat-card")
    private List<WebElement> statCards;

    @FindBy(css = ".stat-value")
    private List<WebElement> statValues;

    @FindBy(css = "button.btn-logout")
    private WebElement logoutButton;

    @FindBy(css = ".expense-item")
    private List<WebElement> expenseItems;

    @FindBy(css = "h2.section-title")
    private WebElement recentExpensesHeading;

    @FindBy(css = ".sidebar")
    private WebElement navigationBar;

    @FindBy(linkText = "Dashboard")
    private WebElement dashboardLink;

    @FindBy(linkText = "My Wallet")
    private WebElement expensesLink;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if on dashboard page
     */
    public boolean isOnDashboardPage() {
        return getCurrentUrl().contains("/dashboard");
    }

    /**
     * Get dashboard title
     */
    public String getDashboardTitle() {
        waitForElementToBeVisible(dashboardTitle);
        return getElementText(dashboardTitle);
    }

    /**
     * Click Add Expense button
     */
    public AddExpensePage clickAddExpenseButton() {
        clickElement(addExpenseButton);
        logger.info("Clicked Add Expense button");
        return new AddExpensePage(driver);
    }

    /**
     * Get total expenses amount
     */
    public String getTotalExpenses() {
        if (statValues.size() > 0) {
            waitForElementToBeVisible(statValues.get(0));
            return getElementText(statValues.get(0));
        }
        return "₹0.00";
    }

    /**
     * Get expense count
     */
    public String getExpenseCount() {
        if (statValues.size() > 1) {
            waitForElementToBeVisible(statValues.get(1));
            return getElementText(statValues.get(1));
        }
        return "0";
    }

    /**
     * Get number of stat cards
     */
    public int getStatCardsCount() {
        return statCards.size();
    }

    /**
     * Click logout button
     */
    public LoginPage logout() {
        clickElement(logoutButton);
        logger.info("Clicked logout button");
        return new LoginPage(driver);
    }

    /**
     * Get recent expenses count
     */
    public int getRecentExpensesCount() {
        return expenseItems.size();
    }

    /**
     * Check if recent expenses section is displayed
     */
    public boolean isRecentExpensesSectionDisplayed() {
        return isElementDisplayed(recentExpensesHeading);
    }

    /**
     * Navigate to Expenses page
     */
    public ExpenseListPage navigateToExpenses() {
        clickElement(expensesLink);
        logger.info("Navigated to Expenses page");
        return new ExpenseListPage(driver);
    }

    /**
     * Check if navigation bar is displayed
     */
    public boolean isNavigationBarDisplayed() {
        return isElementDisplayed(navigationBar);
    }

    /**
     * Wait for dashboard to load
     */
    public void waitForDashboardLoad() {
        waitForElementToBeVisible(dashboardTitle);
        waitForPageLoad();
    }
}
