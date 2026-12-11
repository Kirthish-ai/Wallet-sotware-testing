package com.expensetracker.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

/**
 * Page Object Model for Expense List Page
 */
public class ExpenseListPage extends BasePage {

    @FindBy(css = "h1.section-title")
    private WebElement pageTitle;

    @FindBy(css = ".expense-card")
    private List<WebElement> expenseItems;

    @FindBy(css = ".btn-edit")
    private List<WebElement> editButtons;

    @FindBy(css = ".btn-delete")
    private List<WebElement> deleteButtons;

    @FindBy(css = ".expense-title")
    private List<WebElement> expenseTitles;

    @FindBy(css = ".meta-value")
    private List<WebElement> expenseAmounts;

    @FindBy(css = ".no-data")
    private WebElement noExpensesMessage;

    @FindBy(linkText = "➕ Add New Expense")
    private WebElement addExpenseButton;

    public ExpenseListPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to expense list page
     */
    public void navigateToExpenseListPage(String url) {
        driver.get(url);
        waitForPageLoad();
        logger.info("Navigated to expense list page: " + url);
    }

    /**
     * Check if on expense list page
     */
    public boolean isOnExpenseListPage() {
        return getCurrentUrl().contains("/expenses");
    }

    /**
     * Get page title
     */
    public String getPageHeading() {
        return getElementText(pageTitle);
    }

    /**
     * Get number of expenses
     */
    public int getExpenseCount() {
        return expenseItems.size();
    }

    /**
     * Click edit button for specific expense by index
     */
    public UpdateExpensePage clickEditButton(int index) {
        if (index < editButtons.size()) {
            clickElement(editButtons.get(index));
            logger.info("Clicked edit button for expense at index: " + index);
            return new UpdateExpensePage(driver);
        }
        throw new IndexOutOfBoundsException("Edit button index out of bounds: " + index);
    }

    /**
     * Click delete button for specific expense by index
     */
    public ExpenseListPage clickDeleteButton(int index) {
        if (index < deleteButtons.size()) {
            clickElement(deleteButtons.get(index));
            logger.info("Clicked delete button for expense at index: " + index);
            // Handle confirmation dialog if exists
            try {
                driver.switchTo().alert().accept();
                logger.info("Accepted delete confirmation dialog");
            } catch (Exception e) {
                logger.debug("No alert dialog present");
            }
            return this;
        }
        throw new IndexOutOfBoundsException("Delete button index out of bounds: " + index);
    }

    /**
     * Find expense by title
     */
    public int findExpenseIndexByTitle(String title) {
        for (int i = 0; i < expenseTitles.size(); i++) {
            if (getElementText(expenseTitles.get(i)).equals(title)) {
                logger.info("Found expense with title '" + title + "' at index: " + i);
                return i;
            }
        }
        logger.warn("Expense with title '" + title + "' not found");
        return -1;
    }

    /**
     * Edit expense by title
     */
    public UpdateExpensePage editExpenseByTitle(String title) {
        int index = findExpenseIndexByTitle(title);
        if (index >= 0) {
            return clickEditButton(index);
        }
        throw new RuntimeException("Expense with title '" + title + "' not found");
    }

    /**
     * Delete expense by title
     */
    public ExpenseListPage deleteExpenseByTitle(String title) {
        int index = findExpenseIndexByTitle(title);
        if (index >= 0) {
            return clickDeleteButton(index);
        }
        throw new RuntimeException("Expense with title '" + title + "' not found");
    }

    /**
     * Check if expense exists by title
     */
    public boolean isExpenseDisplayed(String title) {
        return findExpenseIndexByTitle(title) >= 0;
    }

    /**
     * Get no expenses message
     */
    public String getNoExpensesMessage() {
        waitForElementToBeVisible(noExpensesMessage);
        return getElementText(noExpensesMessage);
    }

    /**
     * Click add expense button
     */
    public AddExpensePage clickAddExpenseButton() {
        clickElement(addExpenseButton);
        logger.info("Clicked add expense button");
        return new AddExpensePage(driver);
    }

    /**
     * Get all expense titles
     */
    public List<String> getAllExpenseTitles() {
        return expenseTitles.stream()
                .map(this::getElementText)
                .toList();
    }
}
