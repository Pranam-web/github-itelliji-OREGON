import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenChromeTest {

        public static void main(String[] args) {

            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://elms-sit-main.citigovcloud.com/Account/Login");

            // Create WebDriverWait (Explicit Wait)
            WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(1000));

            System.out.println(driver.getTitle());

            driver.findElement(By.id("UserName")).sendKeys("systemadmin");
            driver.findElement(By.id("Password")).sendKeys("Pass@123");

            // 📸 Take screenshot BEFORE login
            ScreenshotUtil.takeScreenshot(driver,"Before_Login");

            driver.findElement(By.id("btn-login")).click();

            // 📸 Take screenshot AFTER login
            ScreenshotUtil.takeScreenshot(driver,"After_Login");

            System.out.println("Test Pass");
            driver.quit();
        }
    }

