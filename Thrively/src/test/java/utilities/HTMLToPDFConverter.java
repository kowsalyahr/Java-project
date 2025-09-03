package utilities;

import java.io.File;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HTMLToPDFConverter {
	

	public static void generatePDFUsingChrome(String htmlPath, String pdfOutputPath) {
	    try {
	        // Convert to absolute file URI
	        String fileUrl = "file:///" + new File(htmlPath).getAbsolutePath().replace("\\", "/");

	        // Chrome driver setup
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--headless=new"); // 'new' for latest Chrome versions
	        options.addArguments("--disable-gpu");
	        options.addArguments("--print-to-pdf=" + new File(pdfOutputPath).getAbsolutePath());

	        WebDriver driver = new ChromeDriver(options);
	        driver.get(fileUrl);
	        Thread.sleep(3000); // Give time for JavaScript and UI rendering

	        driver.quit();

	        System.out.println("✅ PDF successfully generated at: " + pdfOutputPath);
	    } catch (Exception e) {
	        System.out.println("❌ PDF generation failed");
	        e.printStackTrace();
	    }
	}
}
