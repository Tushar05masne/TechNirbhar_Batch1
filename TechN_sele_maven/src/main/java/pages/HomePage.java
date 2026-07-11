package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class HomePage {

    private static final Logger logger = LoggerFactory.getLogger(HomePage.class);

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private final By nameField = By.id("name");
    private final By emailField = By.id("email");
    private final By phoneField = By.id("phone");
    private final By wikipediaSearch = By.id("Wikipedia1_wikipedia-search-input");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Waits for the page to load
     */
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(wikipediaSearch));
        logger.info("Page loaded successfully");
    }

    /**
     * Enters name in the name field
     * 
     * @param name Name to enter
     */
    public void enterName(String name) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));
        field.clear();
        field.sendKeys(name);
        logger.info("Entered name: {}", name);
    }

    /**
     * Gets the current value in the name field
     * 
     * @return Name field value
     */
    public String getNameFieldValue() {
        WebElement field = driver.findElement(nameField);
        String value = field.getAttribute("value");
        logger.info("Name field value: {}", value);
        return value;
    }

    /**
     * Enters email in the email field
     * 
     * @param email Email to enter
     */
    public void enterEmail(String email) {
        WebElement field = driver.findElement(emailField);
        field.clear();
        field.sendKeys(email);
        logger.info("Entered email: {}", email);
    }

    /**
     * Gets the current value in the email field
     * 
     * @return Email field value
     */
    public String getEmailFieldValue() {
        WebElement field = driver.findElement(emailField);
        String value = field.getAttribute("value");
        logger.info("Email field value: {}", value);
        return value;
    }

    /**
     * Enters phone in the phone field
     * 
     * @param phone Phone to enter
     */
    public void enterPhone(String phone) {
        WebElement field = driver.findElement(phoneField);
        field.clear();
        field.sendKeys(phone);
        logger.info("Entered phone: {}", phone);
    }

    /**
     * Gets the current value in the phone field
     * 
     * @return Phone field value
     */
    public String getPhoneFieldValue() {
        WebElement field = driver.findElement(phoneField);
        String value = field.getAttribute("value");
        logger.info("Phone field value: {}", value);
        return value;
    }
}
