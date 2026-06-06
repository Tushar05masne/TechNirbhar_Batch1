package utilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class CommonUtil {

	public static void implicitWaits_seconds(WebDriver driver, int seconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));

	}

//	public static void CaptureScreenShot(WebDriver driver) throws IOException {
//
//		File Src_folder = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		String RandomNum = RandomString.make(5);
//		String dynamicPath = "C:\\Users\\tusha\\OneDrive\\Desktop\\TechNirbhar\\Selenium_TestNG_FW\\Selenium_TestNG_FW\\ScreenShots\\test"
//				+ RandomNum + ".png";
//		File dest = new File(dynamicPath);
//		FileHandler.copy(Src_folder, dest);
//
//	}
	public static String CaptureScreenShot(WebDriver driver, String testName) throws IOException {
	    File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    String randomNum = RandomString.make(5);
	    String dynamicPath = System.getProperty("user.dir") +
	            "/ScreenShots/" + testName + "_" + randomNum + ".png";
	    File dest = new File(dynamicPath);
	    FileHandler.copy(srcFile, dest);
	    return dynamicPath;  // return path for Extent
	}
	public static void logWithScreenshot(WebDriver driver, String message) {
        try {
            String screenshotPath = CaptureScreenShot(driver, message.replace(" ", "_"));
            ExtentReportListener.getTest().info(message)
                                .addScreenCaptureFromPath(screenshotPath);
        } catch (IOException e) {
            e.printStackTrace();
            ExtentReportListener.getTest().info(message + " (screenshot failed)");
        }
    }

}
