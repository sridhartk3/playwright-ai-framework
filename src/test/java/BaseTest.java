
import com.microsoft.playwright.*;

import pages.LoginPage;

import org.testng.annotations.*;

public class BaseTest {
    private static final ThreadLocal<Playwright> pw = new ThreadLocal<>();
    private static final ThreadLocal<Browser> br = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> ctx = new ThreadLocal<>();
    private static final ThreadLocal<Page> pg = new ThreadLocal<>();

    public Page page() { return pg.get(); }

    @BeforeMethod
    public void setUp() {
        pw.set(Playwright.create());
        boolean headless = !"false".equals(System.getProperty("headless"));
        br.set(pw.get().chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(headless)));
        ctx.set(br.get().newContext());
        pg.set(ctx.get().newPage());
  
        
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (ctx.get() != null) ctx.get().close();
        if (br.get() != null) br.get().close();
        if (pw.get() != null) pw.get().close();
        pg.remove(); ctx.remove(); br.remove(); pw.remove();
    }
}