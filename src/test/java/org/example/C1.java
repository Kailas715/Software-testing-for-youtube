
package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class C1 {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
    }

    // TEST 1: Open YouTube homepage
    @Test(priority = 1)
    public void testYouTubeHomepageLoads() {
        driver.get("https://www.youtube.com/");
        Assert.assertTrue(
                driver.getTitle().toLowerCase().contains("youtube"),
                "YouTube homepage did not load"
        );
    }

    // TEST 2: Verify homepage URL
    @Test(priority = 2)
    public void testHomepageURL() {
        driver.get("https://www.youtube.com/");
        Assert.assertTrue(
                driver.getCurrentUrl().contains("youtube.com"),
                "Incorrect homepage URL"
        );
    }

    // TEST 3: Open video search results
    @Test(priority = 3)
    public void testSearchResultsLoad() {
        driver.get("https://www.youtube.com/results?search_query=cats");
        Assert.assertTrue(
                driver.getTitle().toLowerCase().contains("cats"),
                "Search results did not load"
        );
    }

    // TEST 4: Verify search query in URL
    @Test(priority = 4)
    public void testSearchQueryInURL() {
        driver.get("https://www.youtube.com/results?search_query=music");
        Assert.assertTrue(
                driver.getCurrentUrl().contains("search_query=music"),
                "Search query was not included in URL"
        );
    }

    // TEST 5: Verify search page contains YouTube
    @Test(priority = 5)
    public void testSearchPageTitle() {
        driver.get("https://www.youtube.com/results?search_query=technology");
        Assert.assertTrue(
                driver.getTitle().toLowerCase().contains("youtube"),
                "Search page title is incorrect"
        );
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
