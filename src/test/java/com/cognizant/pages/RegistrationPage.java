package com.cognizant.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class RegistrationPage {
    private WebDriver driver;
    private By firstNameInput = By.id("FirstName");
    private By lastNameInput = By.id("LastName");
    private By emailInput = By.id("Email");
    private By passwordInput = By.id("Password");
    private By confirmPasswordInput = By.id("ConfirmPassword");
    private By registerButton = By.id("register-button");
    private By successMessage = By.cssSelector(".result"); // "Your registration completed"

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToRegistration() {
        driver.get("http://demowebshop.tricentis.com/register");
    }

    public void fillRegistrationForm(String firstName, String lastName, String email, String password, String confirmPassword) {
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(confirmPasswordInput).sendKeys(confirmPassword);
        driver.findElement(registerButton).click();
    }

    // Validate fields (as per scope: just check if elements are present/enabled; extend if needed for full validation)
    public void validateRegistrationFields() {
        Assert.assertTrue(driver.findElement(firstNameInput).isDisplayed(), "Firstname field not displayed");
        Assert.assertTrue(driver.findElement(lastNameInput).isDisplayed(), "Lastname field not displayed");
        Assert.assertTrue(driver.findElement(emailInput).isDisplayed(), "Email field not displayed");
        Assert.assertTrue(driver.findElement(passwordInput).isDisplayed(), "Password field not displayed");
        Assert.assertTrue(driver.findElement(confirmPasswordInput).isDisplayed(), "Confirm password field not displayed");
    }

    public void validateRegistrationSuccess() {
        Assert.assertTrue(driver.findElement(successMessage).isDisplayed(), "Registration success message not displayed");
    }
}