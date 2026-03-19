package PlaywrightScripts;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DynamicWebtableHandling {

	public static void main(String[] args) {
		
		Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));

        Page page = browser.newPage();
        page.navigate("https://demoqa.com/webtables");

        String userName = "Cierra";

        // Step 1: Locate all rows
        Locator rows = page.locator("//table//tbody//tr");

        // Step 2: Loop through rows
        for (int i = 0; i < rows.count(); i++) {

            Locator row = rows.nth(i);

            // Step 3: Check if row contains username
            if (row.locator(":scope").innerText().contains(userName)) {

                System.out.println("User Found!");

                // Step 4: Print full row data using scope
                row.locator(":scope")
                        .allInnerTexts()
                        .forEach(System.out::println);

                // Step 5: Get Salary (5th column)
                String salary = row.locator(":scope td:nth-child(5)").textContent();
                System.out.println("Salary = " + salary);

                // Step 6: Click Edit inside same row
                row.locator(":scope span[title='Edit']").click();

                System.out.println("Edit Clicked");

                break;
            }
        }

        browser.close();
        playwright.close();
    }
}

