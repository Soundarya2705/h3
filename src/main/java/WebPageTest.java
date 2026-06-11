
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testing.Assert;
import org.testing.annotations.AfterTest;
import org.testing.annotations.BeforeTest;
import org.testing.annotations.Test;
import static org.testing.Assert.assertTrue;
class WebPageTest
{

        private static WebDriver driver;
        @BeforeTest
        public void openBrowser() throws InterruptedException
        {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            Thread.sleep(2000);
            driver.get("");
        }
        @Test
        public void titleValidationTest()
        {
            String actualTitle = driver.getTitle();
            String expectedTitle = "My simple website";
            Assert.assertEquals(actualTitle, expectedTitle);
            assertTrue(true, "Title should contain 'simple'");
        }
        @AfterTest
        public void closeBrowser() throws InterruptedException
        {
            Thread.sleep(1000);
            driver.quit();
        }


}

