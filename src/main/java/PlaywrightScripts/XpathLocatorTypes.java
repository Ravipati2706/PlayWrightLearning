package PlaywrightScripts;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class XpathLocatorTypes {

	public static void main(String[] args) {
		
		
		Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));

        Page page = browser.newPage();

        page.navigate("https://selectorshub.com/xpath-practice-page/");

        // Click checkbox for Joe.Root using parent and preceding concept
        page.locator("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")
                .click();

        // Click all checkboxes in table
        Locator checkboxes = page.locator("//table[@id='resultTable']//input[@type='checkbox']");
        for (int i = 0; i < checkboxes.count(); i++) {
            checkboxes.nth(i).click();
        }

        // Click first checkbox
        page.locator("xpath=(//table[@id='resultTable']//input[@type='checkbox'])[1]")
                .click();

        // Click last checkbox
        page.locator("(//table[@id='resultTable']//input[@type='checkbox'])[last()]")
                .click();

//        // Search Amazon links
//        page.locator("//input[@id='twotabsearchtextbox']").fill("Macbook pro");
//
//        Locator totalAmazonLinks = page.locator("//a[contains(text(),'Amazon')]");
//        System.out.println("Total Amazon Links: " + totalAmazonLinks.count());
//
//        List<String> textList = totalAmazonLinks.allInnerTexts();
//        for (String e : textList) {
//            System.out.println(e);
//        }

        browser.close();
        playwright.close();
    }

	}


