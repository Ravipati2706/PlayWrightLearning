package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TextSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Playwright playwright = Playwright.create();

		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page = browser.newPage();

		
//		   Navigate to website
//		  page.navigate("https://www.orangehrm.com/orangehrm-30-day-trial/");
//		  
//		  // Locate links containing text "Privacy Policy" 
//		  Locator links = page.locator("text=Privacy Policy");
//		  
//		  // Loop through matching elements 
//		  for (int i = 0; i < links.count(); i++) {
//		  
//		  String text = links.nth(i).textContent(); 
//		  
//		  System.out.println("Found Text: " +text);
//		  
//		  if (text != null && text.contains("Service Privacy Policy")) {
//		  links.nth(i).click(); 
//		  break; 
//		  } 
//		  }
		
		page.navigate("https://www.opencart.com/index.php?route=cms/demo");
		String header = page.locator("div.container h1:has-text('OpenCart Demonstration')").textContent();
		System.out.println(header);
		
		String demo = page.locator("text=Demo").first().textContent();
		System.out.println(demo);
		 
		
		String login = page.locator("div.navbar-right.hidden-xs a:has-text('Login')").textContent();
		System.out.println(login);
	}

}
