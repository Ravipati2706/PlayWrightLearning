package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class ExampleThroughPWInspector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		try (Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
		        .setHeadless(false));
		      BrowserContext context = browser.newContext();
		      Page page = context.newPage();
		      page.navigate("https://www.amazon.com/");
		      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Hello, sign in Account & Lists")).click();
		      page.navigate("https://www.amazon.com/");
		      page.getByLabel("Open All Categories Menu").click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Electronics")).click();
		      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Cell Phones & Accessories")).click();
		      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sell").setExact(true)).click();
		      page.getByLabel("Amazon", new Page.GetByLabelOptions().setExact(true)).click();
		    }
	}

}
