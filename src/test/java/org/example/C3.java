
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class C3 {

    WebDriver driver;
    WebDriverWait wait;

    String videoURL = "https://www.youtube.com/watch?v=rFZHOHl-L8A";

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // TEST 1: Open YouTube video page
    @Test(priority = 1)
    public void testOpenVideoPage() {
        driver.get(videoURL);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("youtube.com/watch"),
                "YouTube video page did not open"
        );
    }

    // TEST 2: Verify video page title
    @Test(priority = 2)
    public void testVideoTitle() {
        driver.get(videoURL);

        Assert.assertTrue(
                wait.until(ExpectedConditions.titleContains("YouTube")),
                "YouTube video title was not found"
        );
    }

    // TEST 3: Verify video player exists
    @Test(priority = 3)
    public void testVideoPlayerExists() {
        driver.get(videoURL);

        By videoPlayer = By.id("movie_player");

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(videoPlayer))
                        .isDisplayed(),
                "YouTube video player was not found"
        );
    }

    // TEST 4: Verify video controls are available
    @Test(priority = 4)
    public void testVideoControls() {
        driver.get(videoURL);

        By controls = By.cssSelector(".ytp-chrome-controls");

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(controls))
                        .isDisplayed(),
                "Video controls were not found"
        );
    }

    // TEST 5: Verify video page URL
    @Test(priority = 5)
    public void testVideoURL() {
        driver.get(videoURL);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("rFZHOHl-L8A"),
                "Incorrect YouTube video URL"
        );
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
