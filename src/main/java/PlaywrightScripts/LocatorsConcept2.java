package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import java.util.List;

public class LocatorsConcept2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		// Create context and page
		BrowserContext browserContext = browser.newContext();
		Page page = browserContext.newPage();

		page.navigate("https://www.orangehrm.com/30-day-free-trial");

		// -------- Multiple elements example for country drop down in above application --------
		Locator countryOptions = page.locator("select#Form_getForm_Country option");

		// Print total count
		System.out.println("Total country options: " + countryOptions.count());

		// -------- Method 1: Using for loop --------
		/*
		 * for (int i = 0; i < countryOptions.count(); i++) { 
		 * String text = countryOptions.nth(i).textContent(); 
		 * System.out.println(text);
		 * 
		 * }
		 */

		// -------- Method 2: Using List --------
		/*
		 * List<String> optionsTextList = countryOptions.allTextContents(); 
		 * for (String e : optionsTextList) { 
		 * System.out.println(e); 
		 * }
		 */
		

		// -------- Method 3: Using Lambda --------
		List<String> optionsTextList = countryOptions.allTextContents();
		optionsTextList.forEach(ele -> System.out.println(ele));

		// Close
		browserContext.close();
		browser.close();
		playwright.close();
	}
}