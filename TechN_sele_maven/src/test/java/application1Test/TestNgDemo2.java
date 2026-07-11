package application1Test;

import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import base.BaseTest;

public class TestNgDemo2 extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(TestNgDemo2.class);

    @Test
    public void TC2() {
        logger.info("Starting TC2 from TestNgDemo2");
        System.out.println("Hi this is TC2 from TestNgDemo2 class ");
    }
}
