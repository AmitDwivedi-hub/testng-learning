package com.cognizant.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SearchPage {
    private WebDriver driver;
    private By searchInput = By.id("small-searchterms");
    private By searchButton = By.cssSelector(".search-box-button");
    private By booksCategoryLink = By.linkText("Books"); // Top menu
    private By computerBooksLink = By.xpath("//div[@class='product-grid']//a[text()='Computing and Internet']");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToHome() {
        driver.get("http://demowebshop.tricentis.com/");
    }

    public void searchProductInBooks(String searchTerm) {
        driver.findElement(booksCategoryLink).click(); // Go to Books category
        driver.findElement(searchInput).sendKeys(searchTerm);
        driver.findElement(searchButton).click();
    }

    public void clickOnComputerBooks() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(computerBooksLink));
        element.click();
    }

    public void validateSearchResults() {
        // Basic validation: Check if results are displayed; extend as needed
        Assert.assertTrue(driver.getTitle().contains("Computing and Internet"), "Search results page not loaded");
    }
}
