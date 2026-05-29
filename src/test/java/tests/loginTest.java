package tests;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import base.BaseTest;

public class loginTest extends BaseTest{
	@Test
	  void test(Page page) {
	    page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).press("Tab");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("Admin123");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("Tab");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
	    page.getByText("Username", new Page.GetByTextOptions().setExact(true)).click();
	    page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Username$"))).nth(2).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).press("Tab");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).press("Enter");
	    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
	    page.getByText("0h 0m", new Page.GetByTextOptions().setExact(true)).click();
//	    assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("PIM"))).isVisible();
//	    assertThat(page.getByLabel("Sidepanel").getByRole(AriaRole.LIST)).containsText("Leave");
//	    assertThat(page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter comma seperated words..."))).isEmpty();
//	    assertThat(page.locator("#app")).matchesAriaSnapshot("- heading \"Candidates\" [level=5]\n- button \"\"\n- separator\n- text: Job Title -- Select --  Vacancy -- Select --  Hiring Manager -- Select --  Status INTERVIEW SCHEDULED  Candidate Name\n- textbox \"Type for hints...\"\n- text: Keywords\n- textbox \"Enter comma seperated words...\"\n- text: Date of Application\n- textbox \"From\"\n- text: \n- textbox \"To\"\n- text:  Method of Application -- Select -- \n- separator\n- button \"Reset\"\n- button \"Search\"");
	  }
}
