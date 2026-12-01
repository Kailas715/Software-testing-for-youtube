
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

public class C5 {

    WebDriver driver;
    WebDriverWait wait;

    String videoURL = "https://www.youtube.com/watch?v=rFZHOHl-L8A";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openVideo() {
        driver.get(videoURL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("movie_player")
        ));
    }

    @Test(priority = 1)
    public void test1_VideoInteractionPageLoads() {
        openVideo();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("youtube.com/watch")
        );
    }

    @Test(priority = 2)
    public void test2_VideoPlayerIsVisible() {
        openVideo();

        WebElement player = driver.findElement(By.id("movie_player"));

        Assert.assertTrue(player.isDisplayed());
    }

    @Test(priority = 3)
    public void test3_VideoActionToolbarIsAvailable() {
        openVideo();

        WebElement actionToolbar = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("actions")
                )
        );

        Assert.assertTrue(actionToolbar.isDisplayed());
    }

    @Test(priority = 4)
    public void test4_SubscribeControlIsAvailable() {
        openVideo();

        WebElement subscribeButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("ytd-subscribe-button-renderer")
                )
        );

        Assert.assertTrue(subscribeButton.isDisplayed());
    }

    @Test(priority = 5)
    public void test5_CommentSectionContainerExists() {
        openVideo();

        WebElement comments = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("comments")
                )
        );

        Assert.assertNotNull(comments);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
