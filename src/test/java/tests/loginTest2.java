package tests;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class loginTest2 extends BaseTest {
	@Test
	void test() {
		LoginPage loginPage = new LoginPage(page);
		HomePage homePage = new HomePage(page);

		test.info("Navigating to loginpage");
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		test.info("adding user name");
		loginPage.addUsername("Admin");
		
		test.info("adding password");
		loginPage.addPassword("admin123");
		
		test.info("clicking on Login button");
		loginPage.clickLogibButton();
		
		test.info("checking homepage");
		homePage.clickTimeLink();
		
		test.info("all steps are completed");
	}
}
