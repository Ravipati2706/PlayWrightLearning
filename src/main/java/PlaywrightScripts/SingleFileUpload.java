package PlaywrightScripts;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.FilePayload;

public class SingleFileUpload {

	public static void main(String[] args) throws InterruptedException {

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

		Page page = browser.newPage();
		page.navigate("https://davidwalsh.name/demo/multiple-file-upload.php");

//		// ========== Scenario 1: Single File Upload ==========
//		System.out.println("Scenario 1: Single file upload");
//		page.setInputFiles("input#filesToUpload", Paths.get("loginSession.json"));
//		Thread.sleep(3000);
//
//		// ========== Scenario 2: Detach/Clear Single File ==========
//		System.out.println("Scenario 2: Detach single file");
//		page.setInputFiles("input#filesToUpload", new Path[0]); // Empty array to clear
//		Thread.sleep(3000);

		// ========== Scenario 3: Multiple Files Upload ==========
//		System.out.println("Scenario 3: Multiple files upload");
//		page.setInputFiles("input#filesToUpload", new Path[] { Paths.get("loginSession.json"),
//				Paths.get("PlaywrightNotes"), Paths.get("pom.xml") });
//		Thread.sleep(3000);
//		
//		 // ========== Scenario 4: Detach/Clear Multiple Files ==========
//        System.out.println("Scenario 4: Detach multiple files");
//        page.setInputFiles("input#filesToUpload", new Path[0]);
//        Thread.sleep(3000);

		// ========== Scenario 5: Runtime File Upload (Single) ==========
		System.out.println("Scenario 5: Runtime file upload");
		page.setInputFiles("input#filesToUpload", new FilePayload("Ravindra.txt", "text/plain",
				"this is Ravindra here".getBytes(StandardCharsets.UTF_8)));
		Thread.sleep(3000);

		// ========== Scenario 6: Clear Runtime Files ==========
		System.out.println("Scenario 7: Clear runtime files");
		page.setInputFiles("input#filesToUpload", new Path[0]);
		Thread.sleep(3000);

	}

}
