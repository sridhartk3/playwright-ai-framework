import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;

public class Logintest extends BaseTest {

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
