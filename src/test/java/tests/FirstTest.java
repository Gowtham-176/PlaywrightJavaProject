package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {

	@Test
	public void verifyTitle() {
		page.navigate("https://www.google.com");
		if(page.isVisible("buton:has-text('Accept all')")) {
		page.click("button:has-test('Accept all')");
		}
	System.out.println("the page title is: " + page.title());
	}

	/*
	 * public static void main(String[] args) {
	 * 
	 * try (Playwright playwright = Playwright.create()) { Browser browser =
	 * playwright.chromium().launch(new
	 * BrowserType.LaunchOptions().setHeadless(false)); Page page =
	 * browser.newPage(); page.navigate("https://google.com");
	 * System.out.println("The page title is " + page.title()); browser.close(); } }
	 */
}
