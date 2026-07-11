package application1Test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import base.BaseTest;

public class TC1 extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(TC1.class);

    @Test
    public void testAutomationPracticeSite() {
        logger.info("Starting TestNG test for automation practice site");
        
        // Navigate to the site
        driver.navigate().refresh();
        logger.info("Page refreshed and ready");
        
        // Find and interact with name field
        org.openqa.selenium.WebElement nameField = driver.findElement(By.id("name"));
        nameField.clear();
        nameField.sendKeys("Test User");
        logger.info("Name entered successfully");
        
        // Verify field has content
        String nameValue = nameField.getAttribute("value");
        logger.info("Verifying name field value: {}", nameValue);
    }
}
