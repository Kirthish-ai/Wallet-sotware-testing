package com.expensetracker.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object Model for Login Page
 */
public class LoginPage extends BasePage {

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//a[contains(text(),'Register here')]")
    private WebElement registerLink;

    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    @FindBy(css = "h1.auth-title")
    private WebElement pageTitle;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to login page
     */
    public void navigateToLoginPage(String url) {
        driver.get(url);
        waitForPageLoad();
        logger.info("Navigated to login page: " + url);
    }

    /**
     * Enter email
     */
    public LoginPage enterEmail(String email) {
        enterText(emailInput, email);
        return this;
    }

    /**
     * Enter password
     */
    public LoginPage enterPassword(String password) {
        enterText(passwordInput, password);
        return this;
    }

    /**
     * Click login button
     */
    public DashboardPage clickLoginButton() {
        clickElement(loginButton);
        logger.info("Clicked login button");
        return new DashboardPage(driver);
    }

    /**
     * Perform complete login
     */
    public DashboardPage login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        return clickLoginButton();
    }

    /**
     * Click register link
     */
    public RegisterPage clickRegisterLink() {
        clickElement(registerLink);
        logger.info("Clicked register link");
        return new RegisterPage(driver);
    }

    /**
     * Get error message
     */
    public String getErrorMessage() {
        return getElementText(errorMessage);
    }

    /**
     * Check if on login page
     */
    public boolean isOnLoginPage() {
        return getCurrentUrl().contains("/login") || getCurrentUrl().equals("http://localhost:3000/");
    }

    /**
     * Get page title
     */
    public String getPageHeading() {
        return getElementText(pageTitle);
    }
}
