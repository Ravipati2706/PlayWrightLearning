package DropdownHandling;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

public class DropdownUtils {

	 // Select by visible text (label)
    public static void selectByText(Page page, String locator, String text) {
        page.locator(locator).selectOption(new SelectOption().setLabel(text));
    }

    // Select by value
    public static void selectByValue(Page page, String locator, String value) {
        page.locator(locator).selectOption(value);
    }

    // Select by index
    public static void selectByIndex(Page page, String locator, int index) {
        page.locator(locator).selectOption(new SelectOption().setIndex(index));
    }
}


