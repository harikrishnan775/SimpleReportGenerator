package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginTest extends BaseTest {
    @Test
    public void loginOrangeHRM() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        ExtentTest test = extent.createTest("OrangeHRM Login Test");

     // Open OrangeHRM
     test.info("Opening OrangeHRM");
     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

     // Wait for username field
     
     WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
     username.sendKeys("Admin");
     test.info("Entered Username");

     // Enter password
     WebElement password = driver.findElement(By.name("password"));
     password.sendKeys("admin123");
     test.info("Entered Password");

     // Click Login button
     WebElement loginBtn =wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
     loginBtn.click();
     test.info("Clicked Login");

     // Verify dashboard
     WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
     Assert.assertTrue(dashboard.isDisplayed(), "Login should redirect to Dashboard");
     test.pass("Dashboard is visible, login successful ");
    }
}