package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import base.basetest;
import pages.login_page;
import pages.products_page;
import steps.LoginSteps;
import steps.ProductPageSteps;
import utilities.CommonUtil;
import utilities.ExtentReportListener;

@Listeners(utilities.ExtentReportListener.class)

public class product_test extends basetest {

	@Test

	public void Addproduct_Validateproduct() {

		LoginSteps login = new LoginSteps(driver, "positiveLoginTest");
		ProductPageSteps product = new ProductPageSteps(driver, "positiveLoginTest");

		login.loginWithCredentials(driver);
		login.ValidateURL(driver);
		product.addProduct_Andcheckout();

	}

	@Test

	public void checkCartProducts() {

		LoginSteps login = new LoginSteps(driver, "TC2");
		ProductPageSteps product = new ProductPageSteps(driver, "TC2");

		login.loginWithCredentials(driver);
		login.ValidateURL(driver);
		product.addProduct_Andcheckout();

	}
}
