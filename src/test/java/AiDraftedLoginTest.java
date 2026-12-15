import org.testng.annotations.Test;
import pages.LoginPage;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AiDraftedLoginTest extends BaseTest {

    @Test
    public void logoutReturnsToLoginPage() {
        LoginPage login = new LoginPage(page());
        login.open();
        login.login("tomsmith", "SuperSecretPassword!");
        page().locator("a[href='/logout']").click();
        assertThat(page().locator("#flash"))
            .containsText("You logged out of the secure area!");
    }

    @Test
    public void sqlInjectionStringIsRejected() {
        LoginPage login = new LoginPage(page());
        login.open();
        login.login("' OR 1=1 --", "anything");
        assertThat(page().locator("#flash"))
            .containsText("Your username is invalid!");
    }
}