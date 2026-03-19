package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class RelativeLocators {
	static Page page;

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		page = browser.newPage();
		page.navigate("https://selectorshub.com/xpath-practice-page/");
		// page.locator("input[type='checkbox']:left-of(:text('joe.Root'))").first().click();

		selectUser("Joe.Root");
		selectUser("Jasmine.Morgan");
		// String userRole =
		// page.locator("td:right-of(:text('Joe.Root'))").first().textContent();
		System.out.println(getUserRole("Joe.Root"));

		String aboveuser = page.locator("a:above(:text('Joe.Root'))").first().textContent();
		System.out.println(aboveuser);

		String beloweuser = page.locator("a:below(:text('Joe.Root'))").first().textContent();
		System.out.println(beloweuser);

	}

	public static void selectUser(String Username) {

		page.locator("input[type='checkbox']:left-of(:text('" + Username + "'))").first().click();
	}

	public static String getUserRole(String Username) {

		return page.locator("td:right-of(:text('" + Username + "'))").first().textContent();
	}

}