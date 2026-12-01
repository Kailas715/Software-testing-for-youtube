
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

public class C6 {

    WebDriver driver;
    WebDriverWait wait;

    String premiumURL = "https://www.youtube.com/premium";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openPremiumPage() {
        driver.get(premiumURL);

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.tagName("body")
        ));
    }

    @Test(priority = 1)
    public void test1_PremiumPageOpens() {
        openPremiumPage();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("youtube.com")
        );
    }

    @Test(priority = 2)
    public void test2_PremiumPageTitle() {
        openPremiumPage();

        Assert.assertTrue(
                driver.getTitle().contains("YouTube")
        );
    }

    @Test(priority = 3)
    public void test3_PremiumPageBodyIsVisible() {
        openPremiumPage();

        WebElement pageBody = driver.findElement(By.tagName("body"));

        Assert.assertTrue(pageBody.isDisplayed());
    }

    @Test(priority = 4)
    public void test4_PremiumInformationIsDisplayed() {
        openPremiumPage();

        WebElement pageBody = driver.findElement(By.tagName("body"));

        Assert.assertTrue(
                pageBody.getText().toLowerCase().contains("premium")
        );
    }

    @Test(priority = 5)
    public void test5_PremiumPageHasContent() {
        openPremiumPage();

        WebElement pageBody = driver.findElement(By.tagName("body"));

        Assert.assertTrue(
                pageBody.getText().trim().length() > 50
        );
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

