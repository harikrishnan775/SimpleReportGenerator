package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String dest = "reports/screenshots/" + testName + ".png";
            File target = new File(dest);
            target.getParentFile().mkdirs();
            Files.copy(src.toPath(), target.toPath());
            return dest;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
