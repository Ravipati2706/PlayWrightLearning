package DropdownHandling;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class OrangeHRMDropdownHandling {

	public static void main(String[] args) {

		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

			// ✅ Maximize browser
			BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1920, 1080));
			Page page = context.newPage();

			page.navigate("https://www.orangehrm.com/en/contact-sales/");

			String dropdown = "#Form_getForm_Country";
			String optionLocator = "#Form_getForm_Country option";

			String expectedValue = "India";

			// Get all options
			Locator options = page.locator(optionLocator);

			// Loop through options
			for (int i = 0; i < options.count(); i++) {

				String text = options.nth(i).textContent();

				if (text != null && text.trim().equalsIgnoreCase(expectedValue)) {

					// Select using value attribute
					String value = options.nth(i).getAttribute("value");

					page.locator(dropdown).selectOption(value);

					System.out.println("Selected: " + text);
					break;
				}
			}

			// page.waitForTimeout(3000);
			// browser.close();
		}

	}

}
