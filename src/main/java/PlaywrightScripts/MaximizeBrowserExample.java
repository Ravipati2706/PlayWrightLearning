package PlaywrightScripts;

import com.microsoft.playwright.Browser;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import java.util.Arrays;
import com.microsoft.playwright.*;

public class MaximizeBrowserExample {

	public static void main(String[] args) {
		// Get screen size
//        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
//
//        int width = (int) screenSize.getWidth();
//        int height = (int) screenSize.getHeight();
//
//        Playwright playwright = Playwright.create();
//
//        Browser browser = playwright.chromium()
//                .launch(new BrowserType.LaunchOptions().setHeadless(false));
//
//        BrowserContext context = browser.newContext(
//                new Browser.NewContextOptions().setViewportSize(width, height)
//        );
//
//        Page page = context.newPage();
//
//        page.navigate("https://www.amazon.com");
//
//        System.out.println("Width: " + width + " Height: " + height);
//
//        page.waitForTimeout(5000);
//
//        browser.close();
//        playwright.close();

		// Recomended version code

//		Playwright playwright = Playwright.create();
//
//		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//
//		// Best way to maximize
//		BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
//
//		Page page = context.newPage();
//
//		page.navigate("https://www.amazon.com");
//
//		System.out.println("Browser maximized successfully");
//
//		// Keep browser open for observation
//		page.waitForTimeout(5000);
//
//		browser.close();
//		playwright.close();

		// Another approach

		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(Arrays.asList("--start-maximized")));

		// VERY IMPORTANT → disable viewport
		BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));

		Page page = context.newPage();

		page.navigate("https://www.amazon.com");

		System.out.println("Browser maximized successfully");

		page.waitForTimeout(5000);

		browser.close();
		playwright.close();
	}

}
