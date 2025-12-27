package learngautomation;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeLaunch {
    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println("Browser Launcher");
    }

    @Test
    public void testTitle() {
        String title = driver.getTitle();
        // The Google homepage title is usually just "Google"
        assertEquals("Google", title);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("browser closed");
        }
    }
}
