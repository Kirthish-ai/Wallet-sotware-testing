package com.expensetracker.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/**
 * Page Object Model for Update Expense Page
 */
public class UpdateExpensePage extends BasePage {

    @FindBy(css = "input[name='title']")
    private WebElement titleInput;

    @FindBy(css = "input[name='amount']")
    private WebElement amountInput;

    @FindBy(css = "select[name='category']")
    private WebElement categoryDropdown;

    @FindBy(css = "input[name='date']")
    private WebElement dateInput;

    @FindBy(css = "textarea[name='description']")
    private WebElement descriptionTextarea;

    @FindBy(css = ".btn-save")
    private WebElement updateButton;

    @FindBy(css = ".success-message")
    private WebElement successMessage;

    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    @FindBy(css = "h1.auth-title")
    private WebElement pageTitle;

    @FindBy(css = ".btn-cancel")
    private WebElement cancelButton;

    public UpdateExpensePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if on update expense page
     */
    public boolean isOnUpdateExpensePage() {
        return getCurrentUrl().contains("/edit") || getCurrentUrl().contains("/update");
    }

    /**
     * Get current title value
     */
    public String getCurrentTitle() {
        waitForElementToBeVisible(titleInput);
        return titleInput.getAttribute("value");
    }

    /**
     * Get current amount value
     */
    public String getCurrentAmount() {
        waitForElementToBeVisible(amountInput);
        return amountInput.getAttribute("value");
    }

    /**
     * Update title
     */
    public UpdateExpensePage updateTitle(String title) {
        enterText(titleInput, title);
        return this;
    }

    /**
     * Update amount
     */
    public UpdateExpensePage updateAmount(String amount) {
        enterText(amountInput, amount);
        return this;
    }

    /**
     * Update category
     */
    public UpdateExpensePage updateCategory(String category) {
        waitForElementToBeVisible(categoryDropdown);
        Select select = new Select(categoryDropdown);
        select.selectByVisibleText(category);
        logger.info("Updated category to: " + category);
        return this;
    }

    /**
     * Update date
     */
    public UpdateExpensePage updateDate(String date) {
        enterText(dateInput, date);
        return this;
    }

    /**
     * Update description
     */
    public UpdateExpensePage updateDescription(String description) {
        enterText(descriptionTextarea, description);
        return this;
    }

    /**
     * Click update button
     */
    public ExpenseListPage clickUpdateButton() {
        clickElement(updateButton);
        logger.info("Clicked update button");
        return new ExpenseListPage(driver);
    }

    /**
     * Update complete expense
     */
    public ExpenseListPage updateExpense(String title, String amount, String category, String date, String description) {
        if (title != null && !title.isEmpty()) updateTitle(title);
        if (amount != null && !amount.isEmpty()) updateAmount(amount);
        if (category != null && !category.isEmpty()) updateCategory(category);
        if (date != null && !date.isEmpty()) updateDate(date);
        if (description != null && !description.isEmpty()) updateDescription(description);
        
        logger.info("Updated expense with new values");
        return clickUpdateButton();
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
     * Get page title
     */
    public String getPageHeading() {
        return getElementText(pageTitle);
    }

    /**
     * Click cancel button
     */
    public ExpenseListPage clickCancelButton() {
        clickElement(cancelButton);
        logger.info("Clicked cancel button");
        return new ExpenseListPage(driver);
    }
}
