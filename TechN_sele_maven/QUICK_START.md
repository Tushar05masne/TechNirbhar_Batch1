# Quick Start Guide - TechN_sele_maven

## Prerequisites
- Java 11 or higher installed
- Maven 3.6+ installed
- Git (optional)
- An IDE (Eclipse, IntelliJ IDEA, or VS Code)

## Setup Steps

### 1. Navigate to Project Directory
```cmd
cd C:\Users\tusha\OneDrive\Desktop\TechNirbhar\TechN_all_FW_Final\TechNirbhar_Batch1\TechN_sele_maven
```

### 2. Clean and Compile
```cmd
mvn clean compile
```
This will:
- Download all dependencies
- Compile source code
- Compile test code

### 3. Run All Tests
```cmd
mvn test
```

Tests will execute using the TestNG suite defined in `testng.xml`

## Common Commands

### Run Specific Test Class
```cmd
mvn test -Dtest=TestNG_Demo
```

### Run Specific Test Method
```cmd
mvn test -Dtest=TestNG_Demo#TC1_EnterNameField
```

### Skip Tests During Build
```cmd
mvn clean compile -DskipTests=true
```

### Generate HTML Test Reports
```cmd
mvn clean test
type target\surefire-reports\index.html
```

### Check for Dependency Issues
```cmd
mvn dependency:check
```

### Update Dependencies
```cmd
mvn clean dependency:copy-dependencies
```

## Configuration

### Edit Test URL
**File:** `src/test/resources/config.properties`

Change:
```properties
base.url = https://testautomationpractice.blogspot.com/
```

### Edit Excel Paths
```properties
excel.path = src/test/resources/TechNirbhar_batch1.xlsx
output.path = target/generated-resources/example1234.xlsx
```

## File Locations

### Test Classes
- `src/test/java/application1Test/`

### Utility Classes
- `src/main/java/util/`

### Page Objects
- `src/main/java/pages/`

### Configuration
- `src/test/resources/config.properties`

### Test Data
- `src/test/resources/Test.json`
- Test Excel files: `src/test/resources/`

### Build Output
- Compiled classes: `target/classes/`
- Test reports: `target/surefire-reports/`
- Artifacts: `target/`

## Troubleshooting

### Issue: "WebDriver not found"
**Solution:** WebDriverManager automatically downloads the correct ChromeDriver

### Issue: "config.properties not found"
**Solution:** Ensure `src/test/resources/config.properties` exists and is on classpath

### Issue: Tests hang/timeout
**Solution:** 
- Check internet connection (WebDriverManager needs to download driver)
- Increase timeout in BaseTest if needed (currently 10 seconds)

### Issue: "Chrome crashed"
**Solution:** 
- Ensure at least 500MB RAM available
- Close other Chrome instances
- Update Chrome to latest version

### Issue: Port conflicts
**Solution:**
- Tests don't use specific ports
- Issue is likely with system resources
- Restart machine if needed

## IDE Setup

### Eclipse
1. Import project: File → Import → Existing Maven Projects
2. Select project root
3. Eclipse will configure Maven automatically
4. Right-click project → Maven → Update Project

### IntelliJ IDEA
1. File → Open → Select project
2. Select Maven project configuration
3. IntelliJ auto-configures

### VS Code
1. Install Extension: Extension Pack for Java
2. Open project folder
3. Maven Explorer will appear in sidebar

## Writing New Tests

### Template Test Class
```java
package application1Test;

import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import base.BaseTest;
import pages.HomePage;

public class MyNewTest extends BaseTest {
    
    private static final Logger logger = LoggerFactory.getLogger(MyNewTest.class);
    
    @Test
    public void testMyFeature() {
        logger.info("Starting testMyFeature");
        
        // test code here
        // driver is available from BaseTest
        
        HomePage homePage = new HomePage(driver);
        homePage.waitForPageLoad();
        homePage.enterName("Test User");
        
        logger.info("Test completed successfully");
    }
}
```

### Template Page Object
```java
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

public class MyPage {
    
    private static final Logger logger = LoggerFactory.getLogger(MyPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    
    private final By myElement = By.id("element-id");
    
    public MyPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public void interactWithElement(String text) {
        WebElement elem = wait.until(ExpectedConditions.visibilityOfElementLocated(myElement));
        elem.sendKeys(text);
        logger.info("Interacted with element: {}", text);
    }
}
```

## Reading Test Data

### Read Excel
```java
import util.ReadExcel;

String cellValue = ReadExcel.readCell("src/test/resources/data.xlsx", "Sheet1", 0, 1);
```

### Write Excel
```java
import util.WriteExcel;

String[] row = {"1", "John", "25"};
WriteExcel.appendRow("src/test/resources/data.xlsx", "Sheet1", row);
```

### Read JSON
```java
import util.ReadJson;

String value = ReadJson.getValue("src/test/resources/Test.json", "TC1", "name");
```

## Adding Logging

Logging is automatically configured. Use SLF4J:

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

private static final Logger logger = LoggerFactory.getLogger(MyClass.class);

logger.info("Info message: {}", variable);
logger.warn("Warning message: {}", variable);
logger.error("Error message: {}", variable);
logger.debug("Debug message: {}", variable);
```

## CI/CD Integration Example (GitHub Actions)

### Create `.github/workflows/test.yml`
```yaml
name: Run Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 11
        uses: actions/setup-java@v2
        with:
          java-version: '11'
      - name: Run tests
        run: mvn clean test
```

## Performance Tips

1. **Parallel Execution** - Modify testng.xml:
   ```xml
   <suite parallel="methods" thread-count="4">
   ```

2. **Headless Browser** - Modify BaseTest:
   ```java
   ChromeOptions options = new ChromeOptions();
   options.setHeadless(true);
   driver = new ChromeDriver(options);
   ```

3. **Implicit vs Explicit Waits** - Use explicit waits in Page Objects

4. **Test Data Caching** - Pre-load data in @BeforeSuite

## Getting Help

### Check Logs
```cmd
cat target/surefire-reports/*.txt
type target\surefire-reports\*.txt
```

### Run with Debug Output
```cmd
mvn -X test
```

### Check Maven Version
```cmd
mvn --version
```

## Next Steps

1. ✅ Run `mvn clean test` to verify installation
2. ✅ Review test output
3. ✅ Add new test classes following the template
4. ✅ Integrate with CI/CD pipeline
5. ✅ Add reporting capabilities

---

**For detailed information, see README.md and REFACTORING_REPORT.md**
