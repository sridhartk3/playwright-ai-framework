import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FirstTest extends BaseTest {
 

	@DataProvider(name = "logins", parallel = true)
    public Object[][] logins() throws Exception {
        return DataReader.loginData();
    }

    
    
    
    @Test(dataProvider = "logins")
    public void loginTest(LoginData d) {
    	LoginPage login = new LoginPage(page());
        login.open();
        login.login(d.user, d.password);
        Assert.assertTrue(login.message().contains(d.expected));
    }
    
    @Test
    public void validLogin() {
    //    page.navigate("https://the-internet.herokuapp.com/login");
    	LoginPage login = new LoginPage(page());
        login.open();
//        page.locator("#username").fill("tomsmith");
//        page.getByLabel("Password").fill("SuperSecretPassword!");
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
        login.login("tomsmith", "SuperSecretPassword!");
        

        
        
        assertThat(page().locator("#flash")).containsText("You logged into a secure area!");
    }

    @Test
    public void invalidPassword() {
        //page.navigate("https://the-internet.herokuapp.com/login");
    	LoginPage login = new LoginPage(page());
    	login.open();
    	login.login("tomsmith", "SuperSecretPass!");
        assertThat(page().locator("#flash")).containsText("Your password is invalid!");
    }
    
    @Test
    public void invalidUsername() {
       	LoginPage login = new LoginPage(page());
        login.open();
        login.login("tom", "SuperSecretPass!");
        assertThat(page().locator("#flash")).containsText("Your username is invalid!");
    }
    
    @DataProvider(name = "aiLogins", parallel = true)
    public Object[][] aiLogins() throws Exception {
        return DataReader.loginData("/logindata-ai.json");
    }

    @Test(dataProvider = "aiLogins")
    public void aiDataLoginTest(LoginData d) {
        LoginPage login = new LoginPage(page());
        login.open();
        login.login(d.user, d.password);
        Assert.assertTrue(login.message().contains(d.expected),
            d.name + " -> " + login.message());
    }
    
}