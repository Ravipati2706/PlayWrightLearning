package DropdownHandling;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DynamicDropDownHandling {

	public static void main(String[] args) {
		try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium()
                    .launch(new BrowserType.LaunchOptions().setHeadless(false));

            // ✅ Maximize browser
            BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1920, 1080));
			Page page = context.newPage();

            page.navigate("https://www.google.com/");

            // Accept cookies if popup appears
            if (page.locator("text=Accept all").isVisible()) {
                page.locator("text=Accept all").click();
            }

            // Use reusable method
            selectFromDynamicDropdown(
                    page,
                    "//textarea[@id='APjFqb']",          // search box
                    "//ul[@role='listbox']//li",   // suggestions
                    "playwright tutorial"
            );

            page.waitForTimeout(5000);
            browser.close();
        }
    }

    // 🔥 BEST reusable dynamic dropdown method
    public static void selectFromDynamicDropdown(Page page,
                                                 String inputLocator,
                                                 String optionsLocator,
                                                 String valueToSelect) {

        Locator input = page.locator(inputLocator);

        // Step 1: Type value slowly (important for Google)
        input.fill(valueToSelect);

        // Step 2: Wait for suggestions
        page.waitForSelector(optionsLocator);

        Locator options = page.locator(optionsLocator);

        int count = options.count();

        // Step 3: Loop and match
        for (int i = 0; i < count; i++) {

            String text = options.nth(i).textContent();

            if (text != null && text.toLowerCase().contains(valueToSelect.toLowerCase())) {

                options.nth(i).click();
                System.out.println("Selected: " + text);
                break;
            }
        }
	}

}
