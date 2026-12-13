import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.FormData;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HybridFlowTest extends BaseTest {
    private static final String SITE = "https://the-internet.herokuapp.com";

    @Test
    public void loginViaApiThenOpenSecurePage() {
        APIResponse res = page().context().request().post(
            SITE + "/authenticate",
            RequestOptions.create().setForm(
                FormData.create()
                    .set("username", "tomsmith")
                    .set("password", "SuperSecretPassword!")));
        Assert.assertTrue(res.ok());

        page().navigate(SITE + "/secure");
        assertThat(page().locator("h2")).containsText("Secure Area");
    }

    @Test
    public void secureAreaBlockedWithoutLogin() {
        page().navigate(SITE + "/secure");
        assertThat(page().locator("#flash"))
            .containsText("You must login to view the secure area!");
    }
}