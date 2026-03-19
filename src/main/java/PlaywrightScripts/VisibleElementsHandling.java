package PlaywrightScripts;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class VisibleElementsHandling {

	public static void main(String[] args) {

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page = browser.newPage();
		page.navigate("https://wwww.amazon.com/");
		// findingout alla visible links in amazon
		List<String> LinksText = page.locator("a:visible").allInnerTexts();

		for (int i = 0; i < LinksText.size(); i++) {

			System.out.println(LinksText.get(i));
		}

		int Imagescount = page.locator("xpath=//img >> visible = true").count();
		System.out.println(Imagescount);
	}

}
