package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FrameHandleExample {

	public static void main(String[] args) {

		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page = browser.newPage();

//		page.navigate("https://ui.vision/demo/webtest/frames/");
//
//		 // Use frameLocator with src
//        page.frameLocator("frame[src='frame_1.html']")
//                .locator("input[name='mytext1']")
//                .fill("Hello Frame!");
//		
//		System.out.println("Text entered successfully.");
//
//		browser.close();
//		playwright.close();

		// Example:2

		page.navigate("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe");

		// Switch to outer iframe
        FrameLocator outerFrame = page.frameLocator("#iframeResult");

        // Switch to inner iframe
        FrameLocator innerFrame = outerFrame.frameLocator("iframe");

        // Get text inside inner iframe
        String text = innerFrame.locator("h1").textContent();

        System.out.println("Text inside nested iframe: " + text);

        browser.close();
        playwright.close();

	}
}
