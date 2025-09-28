package com.cognizant.tests;

import com.cognizant.pages.LoginPage;
import com.cognizant.pages.RegistrationPage;
import com.cognizant.pages.SearchPage;
import com.cognizant.utils.DriverUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoWebShopTests {
    private WebDriver driver;
    private RegistrationPage registrationPage;
    private LoginPage loginPage;
    private SearchPage searchPage;

    @BeforeMethod(alwaysRun = true)
    public void initializeDriver() {
        DriverUtils.createDriver();
        driver = DriverUtils.getDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        DriverUtils.quitDriver();
    }

    @DataProvider(name = "loginData")
    public Object[][] provideLoginData() {
        return new Object[][] {
                {"TestUser1fn@example.com", "password1"}, // Valid data set 1
                {"TestUser2fn@example.com", "password2"}  // Valid data set 2 (register these users first if needed)
        };
    }

    @Test(priority = 1, groups = {"registration", "regression"})
    public void registrationTest() {
        registrationPage = new RegistrationPage(driver);
        registrationPage.navigateToRegistration();
        registrationPage.validateRegistrationFields();
        registrationPage.fillRegistrationForm("TestUser7fn", "TestUser7ln", "TestUser10fn@example.com", "password7", "password7");
        registrationPage.validateRegistrationSuccess();
    }

    @Test(priority = 2, dataProvider = "loginData", groups = {"login", "regression"})
    public void loginTest(String email, String password) {
        loginPage = new LoginPage(driver);
        loginPage.navigateToLogin();
        loginPage.login(email, password);
        loginPage.validateLoginSuccess(email);
    }

    @Test(priority = 3, invocationCount = 3, groups = {"search", "regression"})
    public void searchTest() {
        searchPage = new SearchPage(driver);
        searchPage.navigateToHome();
        searchPage.searchProductInBooks("Computing"); // Sample search term for Books category
        searchPage.clickOnComputerBooks();
        searchPage.validateSearchResults();
    }
}
