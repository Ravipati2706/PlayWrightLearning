package DropdownHandling;

import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import java.util.Arrays;

public class StaticDropdownTest {

	public static void main(String[] args) {
		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList("--start-maximized")));
                    
                 // VERY IMPORTANT → disable viewport
            		BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));

            Page page = browser.newPage();

            // Navigate to application
            page.navigate("https://www.globalsqa.com/demo-site/select-dropdown-menu/");

            String dropdownLocator = "//div[@class='single_tab_div resp-tab-content resp-tab-content-active']//p//select";

            // 🔹 Using reusable utility methods

            // Select by visible text
            DropdownUtils.selectByText(page, dropdownLocator, "Bolivia, Plurinational State of");

            page.waitForTimeout(2000);

            // Select by value
            DropdownUtils.selectByValue(page, dropdownLocator, "BOL");

            page.waitForTimeout(2000);

            // Select by index
            DropdownUtils.selectByIndex(page, dropdownLocator, 26);

            page.waitForTimeout(3000);

            // Validate selected option
            String selectedValue = page.locator(dropdownLocator).inputValue();
            System.out.println("Selected value: " + selectedValue);

            //browser.close();
        }
    }
}

