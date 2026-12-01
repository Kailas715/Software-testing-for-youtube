
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class C4 {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test(priority = 1)
    public void test1_SearchForMusic() {
        driver.get("https://www.youtube.com/results?search_query=music");

        wait.until(ExpectedConditions.urlContains("search_query=music"));

        Assert.assertTrue(driver.getCurrentUrl().contains("search_query=music"));
    }

    @Test(priority = 2)
    public void test2_SearchForCats() {
        driver.get("https://www.youtube.com/results?search_query=cats");

        wait.until(ExpectedConditions.urlContains("search_query=cats"));

        Assert.assertTrue(driver.getCurrentUrl().contains("search_query=cats"));
    }

    @Test(priority = 3)
    public void test3_SearchForTechnology() {
        driver.get("https://www.youtube.com/results?search_query=technology");

        wait.until(ExpectedConditions.urlContains("search_query=technology"));

        Assert.assertTrue(driver.getCurrentUrl().contains("search_query=technology"));
    }

    @Test(priority = 4)
    public void test4_SearchResultsPageLoads() {
        driver.get("https://www.youtube.com/results?search_query=software+engineering");

        wait.until(ExpectedConditions.titleContains("YouTube"));

        Assert.assertTrue(driver.getTitle().contains("YouTube"));
    }

    @Test(priority = 5)
    public void test5_SearchFieldIsAvailable() {
        driver.get("https://www.youtube.com/results?search_query=testing");

        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("search_query"))
        );

        Assert.assertTrue(searchField.isDisplayed());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

