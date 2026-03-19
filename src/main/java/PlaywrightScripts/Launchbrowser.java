package PlaywrightScripts;

import java.nio.file.Paths;

import javax.naming.Context;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

public class Launchbrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Create Playwright
		Playwright playwright = Playwright.create();

		// Launch browser (Chromium)
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		// Start tracing
		BrowserContext context = browser.newContext();
		context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
		// Create a new page
		Page page = browser.newPage();

		// Navigate to a website
		page.navigate("https://www.amazon.com");

		String title = page.title();

		// Print page title
		System.out.println("Page Title is : " + title);

		String url = page.url();
		System.out.println("url is : " + url);

		// Stop tracing and save trace
		context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("trace.zip")));

		// Close browser
		// browser.close();
		// playwright.close();
	}
}
