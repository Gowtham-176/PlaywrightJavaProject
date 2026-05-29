package pages;

import com.microsoft.playwright.Page;

public class LoginPage 
{
	//final is used because once it is assigned value, it will stay as it is. No one can change. locator will be safe and unchangable. 
	private Page page;
	private final String usernameTextbox = "page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(\"Username\"))";
	private final String passwordTextbox = "page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(\"Password\")";
	private final String loginButton = "page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Login\"))";

	public LoginPage(Page page)
	{
		this.page = page;
	}
	
	public void addUsername(String userName) {
		page.fill(usernameTextbox, userName);
	}
	
	public void addPassword(String password) {
		page.fill(passwordTextbox, password);
	}
	
	public void clickLogibButton()
	{
		page.click(loginButton);
	}
	
	public void login(String userName, String password)
	{
		page.fill(usernameTextbox, userName);
		page.fill(passwordTextbox, password);
		page.click(loginButton);
	}
}
