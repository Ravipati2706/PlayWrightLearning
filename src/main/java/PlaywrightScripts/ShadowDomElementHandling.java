package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ShadowDomElementHandling {

	public static void main(String[] args) {

		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page = browser.newPage();

//		page.navigate("https://books-pwakit.appspot.com/");
//
//		// Shadow DOM element (Playwright automatically pierces shadow root)
//		page.locator("input#input").fill("Playwright");
//
//		page.keyboard().press("Enter");
//
//		System.out.println("Search performed successfully.");
//		
//		String pagetext = page.locator("div.books-desc").textContent();
//		System.out.println(pagetext);

		// 2nd Example

		page.navigate("https://selectorshub.com/xpath-practice-page/");

		page.locator("input#pizza").fill("Vegitables");

		page.keyboard().press("Enter");

		System.out.println("Search performed successfully.");

		String linkText = page.locator("a[href*='shub_training']").nth(0).textContent();
		
		System.out.println(linkText);

//		browser.close();
//		playwright.close();

	}
}