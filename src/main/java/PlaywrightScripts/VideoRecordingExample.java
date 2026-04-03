package PlaywrightScripts;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class VideoRecordingExample {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		// Enable video recording
		BrowserContext context = browser.newContext(
				new Browser.NewContextOptions().setRecordVideoDir(Paths.get("myvideos/")).setRecordVideoSize(1280, 720));

		Page page = context.newPage();

		page.navigate("https://www.amazon.com");

		// Perform some actions
		page.fill("#twotabsearchtextbox", "Playwright Book");
		page.keyboard().press("Enter");

		page.waitForTimeout(5000);

		// IMPORTANT → close context to save video
		context.close();

		browser.close();
		playwright.close();

		System.out.println("Video recorded successfully!");

	}

}
