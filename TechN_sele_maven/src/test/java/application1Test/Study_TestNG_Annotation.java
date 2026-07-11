package application1Test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import base.BaseTest;

public class Study_TestNG_Annotation extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(Study_TestNG_Annotation.class);

    @Test
    public void TC1() {
        logger.info("Executing TC1");
        System.out.println("Hi this is TC1 from Study_TestNG_Annotation ");
    }

    @Test
    public void TC2() {
        logger.info("Executing TC2");
        System.out.println("Hi this is TC2 from Study_TestNG_Annotation ");
    }

    @Test
    public void TC3() {
        logger.info("Executing TC3");
        System.out.println("Hi this is TC3 from Study_TestNG_Annotation ");
    }

    @Test
    public void TC4() {
        logger.info("Executing TC4");
        System.out.println("Hi this is TC4 from Study_TestNG_Annotation ");
    }

    @Test
    public void TC5() {
        logger.info("Executing TC5");
        System.out.println("Hi this is TC5 from Study_TestNG_Annotation ");
    }

    @BeforeMethod
    public void beforeMethod() {
        logger.info("Running @BeforeMethod");
        System.out.println("Hi this is beforeMethod from Study_TestNG_Annotation ");
    }

    @AfterMethod
    public void afterMethod() {
        logger.info("Running @AfterMethod");
        System.out.println("Hi this is afterMethod from Study_TestNG_Annotation ");
    }

    @BeforeClass
    public void beforeClass() {
        logger.info("Running @BeforeClass");
        System.out.println("Hi this is beforeClass from Study_TestNG_Annotation ");
    }

    @AfterClass
    public void afterClass() {
        logger.info("Running @AfterClass");
        System.out.println("Hi this is afterClass from Study_TestNG_Annotation ");
    }

    @BeforeTest
    public void beforeTest() {
        logger.info("Running @BeforeTest");
        System.out.println("Hi this is beforeTest from Study_TestNG_Annotation ");
    }

    @AfterTest
    public void afterTest() {
        logger.info("Running @AfterTest");
        System.out.println("Hi this is afterTest from Study_TestNG_Annotation ");
    }

    @BeforeSuite
    public void beforeSuite() {
        logger.info("Running @BeforeSuite");
        System.out.println("Hi this is beforeSuite from Study_TestNG_Annotation ");
    }

    @AfterSuite
    public void afterSuite() {
        logger.info("Running @AfterSuite");
        System.out.println("Hi this is afterSuite from Study_TestNG_Annotation ");
    }
}
