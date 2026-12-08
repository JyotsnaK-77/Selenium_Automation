package oct29th_browser_validation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Browser_Validation {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		System.out.println("Chrome browser launched successfully");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://watch.thechosen.tv");
		System.out.println("Website opened successfully");
		Thread.sleep(5000);
		// Retrieves the web page title and stores it in a String variable
		String s=driver.getTitle();
		// Prints the web page title
		System.out.println(s);
		// Prints the number of characters in the web page title
		System.out.println(s.length());
		                 //OR
		// Retrieves the web page title, calculates its length, and prints it directly
		System.out.println(driver.getTitle().length());
		// Retrieves the current web page URL and stores it in a String variable
		String d=driver.getCurrentUrl();
		// Prints the current web page URL
		System.out.println(d);
		// Prints the number of characters in the current web page URL
		System.out.println(d.length());
		                  //OR
		// Retrieves the current web page URL, calculates its length, and prints it directly without storing it in a variable
		System.out.println(driver.getCurrentUrl().length());
		// We can write both ways, but using a String variable is better because we can reuse the stored title for String methods and conditions.
		driver.quit();
	}

}
