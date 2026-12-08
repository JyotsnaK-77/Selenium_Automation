package oct29th_browser_validation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Protocol {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://watch.thechosen.tv");
		Thread.sleep(5000);
		 // Get the current URL from the browser
		String actual = driver.getCurrentUrl();
		 // Print the actual URL
		System.out.println(actual);
		// Store the expected protocol
		String expected = "https";
	      // Print the expected protocol
		System.out.println(expected);
        // Check whether the actual URL starts with the expected protocol
		if(actual.startsWith(expected))
		{
			// Print the success message if the protocol matches
			System.out.println("The URL starts with "+actual+" with the expected " +expected);
		}
		else
		{
			// Print the failure message if the protocol doesn't match
			System.out.println("The URL doesn't start with  "+actual+" with the expected " +expected);
		}
		 // Close the browser
		driver.quit();		
	}

}
