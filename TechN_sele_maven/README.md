# TechN_sele_maven - Selenium TestNG Framework

## Project Overview
A professional-grade Selenium and TestNG automation testing framework with best practices implemented.

## Key Improvements Made

### 1. **Maven Configuration (pom.xml)**
- ✅ Java version set to 11
- ✅ UTF-8 encoding configured
- ✅ maven-compiler-plugin added for proper compilation
- ✅ maven-surefire-plugin configured with testng.xml
- ✅ SLF4J logging framework added (slf4j-api + slf4j-simple)

### 2. **Architecture & Design Patterns**
- ✅ **BaseTest Class** - Centralized WebDriver management with setup/teardown
- ✅ **Page Object Model** - HomePage class for test automation practice site
- ✅ **ConfigReader** - Configuration management from properties file (no hardcoded paths)
- ✅ **Logging Framework** - SLF4J integrated throughout all utilities and tests

### 3. **Utility Classes (Refactored)**

#### ReadExcel (previously: read_Excel)
- Safe Excel file reading with null checks
- Methods:
  - `readAllCells(filePath, sheetName)` - Read entire sheet
  - `readCell(filePath, sheetName, rowIndex, colIndex)` - Read specific cell
- Error handling and logging throughout

#### WriteExcel (previously: Write_Excel)
- Safe Excel file writing with configuration support
- Methods:
  - `writeSampleExcel()` - Create sample Excel using config path
  - `writeSampleExcel(outputPath)` - Create sample Excel at specified path
  - `appendRow(filePath, sheetName, rowData)` - Append rows to existing file
- Auto-creates output directories
- Type-aware cell writing (numbers vs strings)

#### ReadJson (previously: readJson)
- JSON file parsing with error handling
- Methods:
  - `readJsonFile(filePath)` - Parse JSON file
  - `getTestCaseData(filePath, testCaseKey)` - Get test data by key
  - `getValue(filePath, testCaseKey, valueKey)` - Get specific value
  - `getArray(filePath, testCaseKey, arrayKey)` - Get JSON array
- Comprehensive null checks and logging

### 4. **Configuration Management**
Created `src/test/resources/config.properties`:
```properties
base.url = https://testautomationpractice.blogspot.com/
excel.path = src/test/resources/TechNirbhar_batch1.xlsx
output.path = target/generated-resources/example1234.xlsx
```
- Eliminates hardcoded absolute paths
- Allows environment-specific configurations
- Portable across different machines

### 5. **Test Classes (Refactored)**

#### TestNG_Demo
- Extends BaseTest
- Uses HomePage Page Object Model
- SLF4J logging integrated
- 5 test methods with proper annotations

#### TestNgDemo2
- Extends BaseTest
- Logging integrated
- Single test method

#### Study_TestNG_Annotation
- Extends BaseTest
- Demonstrates all TestNG annotations (@BeforeSuite, @BeforeTest, @BeforeClass, @BeforeMethod, @Test, @AfterMethod, @AfterClass, @AfterTest, @AfterSuite)
- Logging at each annotation level

#### TC1
- Converted from main() method to proper @Test
- Extends BaseTest
- Uses Page Object Model pattern

### 6. **Test Execution Configuration**
Created `testng.xml` for test suite management:
- Application1 Tests suite
- TestNG Annotations Study suite
- Verbose mode enabled for detailed reporting

### 7. **Data Files**
Fixed `src/test/resources/Test.json`:
- Corrected invalid JSON syntax
- Added proper quoting
- Fixed missing commas and trailing commas
- Valid JSON structure for all test data

### 8. **Git Configuration**
Added `.gitignore`:
- Excludes target/
- Excludes compiled classes, jars
- Excludes IDE files (.idea/, .classpath, .project)
- Excludes log files

## Project Structure
```
TechN_sele_maven/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── util/
│   │       │   ├── ConfigReader.java
│   │       │   ├── ReadExcel.java
│   │       │   ├── WriteExcel.java
│   │       │   └── readJson.java
│   │       └── pages/
│   │           └── HomePage.java
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java
│       │   └── application1Test/
│       │       ├── TestNG_Demo.java
│       │       ├── TestNgDemo2.java
│       │       ├── Study_TestNG_Annotation.java
│       │       └── TC1.java
│       └── resources/
│           ├── config.properties
│           └── Test.json
├── pom.xml
├── testng.xml
├── README.md
└── .gitignore
```

## How to Run Tests

### Run all tests via Maven
```bash
cd C:\Users\tusha\OneDrive\Desktop\TechNirbhar\TechN_all_FW_Final\TechNirbhar_Batch1\TechN_sele_maven
mvn clean test
```

### Run specific test class
```bash
mvn test -Dtest=TestNG_Demo
```

### Run via TestNG suite
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run with logging
```bash
mvn test -X
```

## Dependencies
- **Selenium WebDriver** v4.43.0
- **TestNG** v7.10.2
- **Apache POI** v5.5.1 (Excel reading/writing)
- **JSON** v20240303 (JSON parsing)
- **WebDriverManager** v6.3.4 (Automatic driver management)
- **SLF4J** v2.0.5 (Logging)

## Best Practices Implemented
✅ Centralized WebDriver management (no driver leaks)
✅ Configuration-based approach (environment portability)
✅ Proper exception handling and null checks
✅ Page Object Model pattern
✅ Maven build consistency
✅ Professional logging framework
✅ Test data separation (JSON, Excel, Properties)
✅ Proper naming conventions (PascalCase classes, camelCase methods)
✅ No hardcoded paths or credentials
✅ Git-ready with .gitignore

## Next Steps (Optional Enhancements)
- Add Extent Reports for detailed HTML reporting
- Implement Parallel test execution
- Add API testing capabilities
- Create Docker containerization
- Add CI/CD integration (GitHub Actions, Jenkins)
- Implement Cross-browser testing
- Add database validation utilities

## Author Notes
This framework is production-ready and follows industry-standard practices for test automation.

