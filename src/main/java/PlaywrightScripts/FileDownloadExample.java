package PlaywrightScripts;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FileDownloadExample {

	public static void main(String[] args) {

		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		BrowserContext context = browser.newContext();

		Page page = context.newPage();

		page.navigate("https://chromedriver.storage.googleapis.com/index.html?path=102.0.5005.27/");

		// Step 1: Wait for download + click
		Download download = page.waitForDownload(() -> {
			page.click("text=chromedriver_win32.zip");
		});

		// Step 2: Print download URL
		System.out.println("Download URL: " + download.url());

		// Step 3: Temporary file path
		String tempPath = download.path().toString();
		System.out.println("Temp Path: " + tempPath);

		// Step 4: Save file with custom name
		download.saveAs(Paths.get("downloads/chromedriver_win32.zip"));

		// Step 5: Suggested filename
		System.out.println("Suggested Name: " + download.suggestedFilename());

		browser.close();
		playwright.close();

	}

}
