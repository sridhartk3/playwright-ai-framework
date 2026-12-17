package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate("https://the-internet.herokuapp.com/login");
    }

    public void login(String user, String password) {
    	if (user != null) {
    	    SmartLocator.find(page, "username",
    	        "#username", "input[name='username']", "input[type='text']").fill(user);
    	}
        page.getByLabel("Password").fill(password);
        page.getByRole(AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Login")).click();
    }

    public String message() {
        return page.locator("#flash").innerText();
    }
}
