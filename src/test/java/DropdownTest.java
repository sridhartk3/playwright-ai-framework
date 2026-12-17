
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DropdownPage;

public class DropdownTest extends BaseTest {

    @Test
    public void selectOption2() {
        DropdownPage dropdown = new DropdownPage(page());
        dropdown.open();
        dropdown.selectByValue("2");
        Assert.assertEquals(dropdown.selectedValue(), "2");
    }
}