package application1Test;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import base.BaseTest;
import pages.HomePage;

public class TestNG_Demo extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(TestNG_Demo.class);

    @Test
    public void TC1_EnterNameField() {
        logger.info("Starting TC1_EnterNameField");
        HomePage homePage = new HomePage(driver);
        homePage.waitForPageLoad();
        
        homePage.enterName("Monika");
        String enteredName = homePage.getNameFieldValue();
        logger.info("Entered name: {}", enteredName);
        Reporter.log("Name field populated with: " + enteredName, true);
    }

    @Test
    public void TC2_TestMessage() {
        logger.info("Starting TC2_TestMessage");
        System.out.println("Hello this is TC 2 and it passes");
        Reporter.log("TC2 executed successfully", true);
    }

    @Test
    public void TC3_AnotherTest() {
        logger.info("Starting TC3_AnotherTest");
        System.out.println("Hello this is TC 3 - passes");
        Reporter.log("TC3 completed", true);
    }

    @Test
    public void m1() {
        logger.info("Starting m1 test");
        System.out.println("Hi this is m1 method");
        Reporter.log("m1 method executed", true);
    }

    @Test
    public void m2() {
        logger.info("Starting m2 test");
        System.out.println("Hello this is m2 and it passes");
        Reporter.log("m2 method executed", true);
    }
}

