package PlaywrightScripts;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class UseSavedSession {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		BrowserContext context = browser
				.newContext(new Browser.NewContextOptions().setStorageStatePath(Paths.get("loginSession.json")));

		Page page = context.newPage();

		// Directly open dashboard without login
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");

		System.out.println("Session Reused - No Login Needed");

		//browser.close();
		//playwright.close();

	}

}
