import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String fileName) {

        try {
            // Take screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Create folder if not exists
            File folder = new File(System.getProperty("user.dir") + "\\screenshots");
            if (!folder.exists()) {
                folder.mkdir();
            }

            // Correct file path (BEST PRACTICE)
            String path = System.getProperty("user.dir")
                    + "\\screenshots\\"
                    + fileName + ".png";

            File dest = new File(path);

            // Save file
            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot saved at: " + path);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}