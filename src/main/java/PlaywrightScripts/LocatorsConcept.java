package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LocatorsConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		// Create context and page
		BrowserContext browserContext = browser.newContext();
		Page page = browserContext.newPage();

		page.navigate("https://academy.naveenautomationlabs.com/");

		// ---------------- SINGLE ELEMENT EXAMPLE ----------------
//         Locator EC = page.locator("text = EXPLORE COURSES");
//         EC.hover();
//         EC.click();

		// ---------------- MULTIPLE ELEMENT EXAMPLE ----------------
		Locator loginBtn = page.locator("text = Login");
		int totalLogins = loginBtn.count();
		System.out.println(totalLogins);
		loginBtn.first().click();
	}

}
