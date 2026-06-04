package Assignments;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.crm.BaseClass.Base;

public class ScreenShotOfAnyYoutubePage extends Base {

    @Test
    public void youtube() throws InterruptedException, IOException {
        String expectedUrl ="https://www.youtube.com/user/nopCommerce";
        // Scroll to footer
        Actions act = new Actions(driver);
        WebElement element = driver.findElement(By.linkText("Facebook"));
        act.scrollToElement(element).perform();
        Thread.sleep(2000);

        driver.findElement(By.linkText("YouTube")).click();
        Thread.sleep(2000);

        String parent = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for(String window : allWindows) {
            driver.switchTo().window(window);
            String actualUrl = driver.getCurrentUrl();
            if(actualUrl.contains("youtube")) {
                TakesScreenshot ts =
                        (TakesScreenshot) driver;

                File from = ts.getScreenshotAs(OutputType.FILE);
                File to = new File("C:\\SeleniumCourse\\com.crm.AdvanceM8\\src\\test\\resources\\ScreenShot\\youtube.png");

                FileHandler.copy(from, to);
                System.out.println("Screenshot captured successfully");
                break;
            }
        }
        driver.quit(); 
    }
} 