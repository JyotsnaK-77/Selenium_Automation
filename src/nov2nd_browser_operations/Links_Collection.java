package nov2nd_browser_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links_Collection {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Open the Google website
		driver.get("https://www.google.com");
		// Locate all anchor (a) tags on the web page and store them in a List of WebElements
		List<WebElement> links = driver.findElements(By.tagName("a"));
		// Get the total number of links present in the List
		int linksize = links.size();
		 // Print the total number of links in the console
		System.out.println(linksize);
		// Iterate through each WebElement in the List using an enhanced for loop
		for (WebElement each : links) {
			// Retrieve and print the visible text of each link
			System.out.println(each.getText());
			 // Retrieve and print the URL associated with each link
			System.out.println(each.getAttribute("href"));
		}
		driver.quit();
	}
}
