package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import java.util.logging.Logger;

public class SmartLocator {
    private static final Logger LOG = Logger.getLogger("SmartLocator");

    public static Locator find(Page page, String name, String... selectors) {
        for (int i = 0; i < selectors.length; i++) {
            Locator loc = page.locator(selectors[i]).first();
            try {
                loc.waitFor(new Locator.WaitForOptions().setTimeout(i == 0 ? 5000 : 2000));
                if (i > 0) {
                    LOG.warning("Healed locator '" + name + "': primary failed, used " + selectors[i]);
                }
                return loc;
            } catch (PlaywrightException e) {
                // try the next selector
            }
        }
        throw new RuntimeException("No locator matched for '" + name + "'");
    }
}
