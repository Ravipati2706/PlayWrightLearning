package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class JSPopupHandling {

	public static void main(String[] args) {
		
		 Playwright playwright = Playwright.create();
	        Browser browser = playwright.chromium()
	                .launch(new BrowserType.LaunchOptions().setHeadless(false));

	        Page page = browser.newPage();
	        page.navigate("https://the-internet.herokuapp.com/javascript_alerts");

	        page.onDialog(dialog -> {
	            System.out.println("Popup Type: " + dialog.type());
	            System.out.println("Popup Message: " + dialog.message());
	            dialog.accept("Automation");
	        });

	        page.click("text=Click for JS Alert");
	        page.click("text=Click for JS Confirm");
	        page.click("text=Click for JS Prompt");

	        browser.close();
	        playwright.close();

	}

}
