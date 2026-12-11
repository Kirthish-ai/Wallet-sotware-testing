package com.expensetracker.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/**
 * Page Object Model for Add Expense Page
 */
public class AddExpensePage extends BasePage {

    @FindBy(id = "title")
    private WebElement titleInput;

    @FindBy(id = "amount")
    private WebElement amountInput;

    @FindBy(id = "category")
    private WebElement categoryDropdown;

    @FindBy(id = "date")
    private WebElement dateInput;

    @FindBy(id = "description")
    private WebElement descriptionTextarea;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    @FindBy(css = ".success-message")
    private WebElement successMessage;

    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    @FindBy(css = "h1.auth-title")
    private WebElement pageTitle;

    @FindBy(xpath = "//button[contains(text(),'Cancel')]")
    private WebElement cancelButton;

    public AddExpensePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to add expense page
     */
    public void navigateToAddExpensePage(String url) {
        driver.get(url);
        waitForPageLoad();
        logger.info("Navigated to add expense page: " + url);
    }

    /**
     * Enter expense title
     */
    public AddExpensePage enterTitle(String title) {
        enterText(titleInput, title);
        return this;
    }

    /**
     * Enter expense amount
     */
    public AddExpensePage enterAmount(String amount) {
        enterText(amountInput, amount);
        return this;
    }

    /**
     * Select category
     */
    public AddExpensePage selectCategory(String category) {
        waitForElementToBeVisible(categoryDropdown);
        Select select = new Select(categoryDropdown);
        select.selectByVisibleText(category);
        logger.info("Selected category: " + category);
        return this;
    }

    /**
     * Enter date
     */
    public AddExpensePage enterDate(String date) {
        enterText(dateInput, date);
        return this;
    }

    /**
     * Enter description
     */
    public AddExpensePage enterDescription(String description) {
        enterText(descriptionTextarea, description);
        return this;
    }

    /**
     * Click submit button
     */
    public AddExpensePage clickSubmitButton() {
        clickElement(submitButton);
        logger.info("Clicked submit button");
        return this;
    }

    /**
     * Add complete expense
     */
    public AddExpensePage addExpense(String title, String amount, String category, String date, String description) {
        enterTitle(title);
        enterAmount(amount);
        selectCategory(category);
        enterDate(date);
        enterDescription(description);
        clickSubmitButton();
        logger.info("Added expense: " + title);
        return this;
    }

    /**
     * Get success message
     */
    public String getSuccessMessage() {
        waitForElementToBeVisible(successMessage);
        return getElementText(successMessage);
    }

    /**
     * Get error message
     */
    public String getErrorMessage() {
        waitForElementToBeVisible(errorMessage);
        return getElementText(errorMessage);
    }

    /**
     * Check if on add expense page
     */
    public boolean isOnAddExpensePage() {
        return getCurrentUrl().contains("/add-expense") || getCurrentUrl().contains("/expenses/new");
    }

    /**
     * Get page title
     */
    public String getPageHeading() {
        return getElementText(pageTitle);
    }

    /**
     * Click cancel button
     */
    public DashboardPage clickCancelButton() {
        clickElement(cancelButton);
        logger.info("Clicked cancel button");
        return new DashboardPage(driver);
    }

    /**
     * Navigate back to dashboard
     */
    public DashboardPage navigateToDashboard() {
        driver.navigate().back();
        logger.info("Navigated back to dashboard");
        return new DashboardPage(driver);
    }
}
