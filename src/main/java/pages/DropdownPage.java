package pages;

import com.microsoft.playwright.Page;

public class DropdownPage {
    private final Page page;

    public DropdownPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate("https://the-internet.herokuapp.com/dropdown");
    }

    public void selectByValue(String value) {
        page.locator("#dropdown").selectOption(value);
    }

    public String selectedValue() {
        return page.locator("#dropdown").inputValue();
    }
}