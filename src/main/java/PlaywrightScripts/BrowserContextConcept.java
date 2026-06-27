package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserContextConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Playwright playwright = Playwright.create();

	        // Launch browser
	        Browser browser = playwright.chromium()
	                .launch(new BrowserType.LaunchOptions().setHeadless(false));

	        // ------------------ Context 1 ------------------
	        BrowserContext context1 = browser.newContext();
	        Page page1 = context1.newPage();

	        page1.navigate("https://www.orangehrm.com/orangehrm-30-day-trial");
	        page1.fill("#Form_getForm_subdomain", "Ravindra");
	        System.out.println("Page1 Title: " + page1.title());

	        // ------------------ Context 2 ------------------
	        BrowserContext context2 = browser.newContext();
	        Page page2 = context2.newPage();

	        page2.navigate("https://testautomationpractice.blogspot.com/");
	        page2.fill("#search_query_top", "Dress");
	        System.out.println("Page2 Title: " + page2.title());

	        // ------------------ Context 3 ------------------
	        BrowserContext context3 = browser.newContext();
	        Page page3 = context3.newPage();

	        page3.navigate("https://www.google.com/");
	        System.out.println("Page3 Title: " + page3.title());

	        // Close contexts
//	        context1.close();
//	        context2.close();
//	        context3.close();
//
//	        browser.close();
//	        playwright.close();
	    }

	}


