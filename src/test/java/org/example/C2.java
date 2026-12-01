
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class C2 {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // TEST 1: Open YouTube homepage
    @Test(priority = 1)
    public void testAccountHomepageAccess() {
        driver.get("https://www.youtube.com/");
        Assert.assertTrue(
                driver.getCurrentUrl().contains("youtube.com"),
                "YouTube homepage was not accessible"
        );
    }

    // TEST 2: Verify sign-in button is available
    @Test(priority = 2)
    public void testSignInButtonAvailable() {
        driver.get("https://www.youtube.com/");

        By signInButton = By.xpath(
                "//a[contains(@href,'ServiceLogin') or contains(@href,'accounts.google.com')]"
        );

        Assert.assertTrue(
                wait.until(ExpectedConditions.presenceOfElementLocated(signInButton))
                        .isDisplayed(),
                "Sign-in option was not displayed"
        );
    }

    // TEST 3: Verify sign-in page opens
    @Test(priority = 3)
    public void testSignInPageOpens() {
        driver.get("https://www.youtube.com/");

        By signInButton = By.xpath(
                "//a[contains(@href,'ServiceLogin') or contains(@href,'accounts.google.com')]"
        );

        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();

        wait.until(ExpectedConditions.urlContains("accounts.google.com"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("accounts.google.com"),
                "Google sign-in page did not open"
        );
    }

    // TEST 4: Verify sign-in page has an email field
    @Test(priority = 4)
    public void testEmailFieldAvailable() {
        driver.get("https://accounts.google.com/");

        By emailField = By.id("identifierId");

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
                        .isDisplayed(),
                "Email field was not displayed"
        );
    }

    // TEST 5: Verify sign-in page title
    @Test(priority = 5)
    public void testSignInPageTitle() {
        driver.get("https://accounts.google.com/");

        Assert.assertTrue(
                driver.getTitle().toLowerCase().contains("sign in")
                        || driver.getTitle().toLowerCase().contains("google"),
                "Sign-in page title was incorrect"
        );
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
