package com.cognizant.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
    private WebDriver driver;
    private By emailInput = By.id("Email");
    private By passwordInput = By.id("Password");
    private By loginButton = By.cssSelector(".login-button");
    private By accountLink = By.cssSelector(".account"); // After login, shows email

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToLogin() {
        driver.get("http://demowebshop.tricentis.com/login");
    }

    public void login(String email, String password) {
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public void validateLoginSuccess(String expectedEmail) {
        String actualEmail = driver.findElement(accountLink).getText();
        Assert.assertEquals(actualEmail, expectedEmail, "Login failed or incorrect account displayed");
    }
}
