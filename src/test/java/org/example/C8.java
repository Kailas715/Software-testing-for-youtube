
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

public class C8 {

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

    public void verifyYouTubePage(String url) {
        driver.get(url);

        WebElement body = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("body"))
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("youtube.com"),
                "The page did not open on YouTube."
        );

        Assert.assertTrue(body.isDisplayed(),
                "The page body is not visible.");

        Assert.assertFalse(driver.getTitle().isEmpty(),
                "The page title is empty.");
    }

    @Test(priority = 1)
    public void test1_YouTubeHomepageNavigation() {
        verifyYouTubePage("https://www.youtube.com/");
    }

    @Test(priority = 2)
    public void test2_YouTubeExploreNavigation() {
        verifyYouTubePage("https://www.youtube.com/feed/explore");
    }

    @Test(priority = 3)
    public void test3_YouTubeShortsNavigation() {
        verifyYouTubePage("https://www.youtube.com/shorts");
    }

    @Test(priority = 4)
    public void test4_YouTubeGamingNavigation() {
        verifyYouTubePage("https://www.youtube.com/gaming");
    }

    @Test(priority = 5)
    public void test5_YouTubeMusicNavigation() {
        verifyYouTubePage("https://www.youtube.com/music");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

