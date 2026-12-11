package com.expensetracker.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object Model for Registration Page
 */
public class RegisterPage extends BasePage {

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement registerButton;

    @FindBy(xpath = "//a[contains(text(),'Login here')]")
    private WebElement loginLink;

    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    @FindBy(css = ".success-message")
    private WebElement successMessage;

    @FindBy(css = "h1.auth-title")
    private WebElement pageTitle;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to register page
     */
    public void navigateToRegisterPage(String url) {
        driver.get(url);
        waitForPageLoad();
        logger.info("Navigated to register page: " + url);
    }

    /**
     * Enter username
     */
    public RegisterPage enterUsername(String username) {
        enterText(usernameInput, username);
        return this;
    }

    /**
     * Enter email
     */
    public RegisterPage enterEmail(String email) {
        enterText(emailInput, email);
        return this;
    }

    /**
     * Enter password
     */
    public RegisterPage enterPassword(String password) {
        enterText(passwordInput, password);
        return this;
    }

    /**
     * Click register button
     */
    public RegisterPage clickRegisterButton() {
        clickElement(registerButton);
        logger.info("Clicked register button");
        return this;
    }

    /**
     * Perform complete registration
     */
    public RegisterPage register(String username, String email, String password) {
        enterUsername(username);
        enterEmail(email);
        enterPassword(password);
        clickRegisterButton();
        return this;
    }

    /**
     * Click login link
     */
    public LoginPage clickLoginLink() {
        clickElement(loginLink);
        logger.info("Clicked login link");
        return new LoginPage(driver);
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
     * Check if on register page
     */
    public boolean isOnRegisterPage() {
        return getCurrentUrl().contains("/register");
    }

    /**
     * Get page heading
     */
    public String getPageHeading() {
        return getElementText(pageTitle);
    }

    /**
     * Check if username field is displayed
     */
    public boolean isUsernameFieldDisplayed() {
        return isElementDisplayed(usernameInput);
    }
}
