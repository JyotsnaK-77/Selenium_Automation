package nov10th_multiple_windows;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Gmail_Language_Window_Handling {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://accounts.google.com");
		Thread.sleep(3000);
		// Find the Help link
		WebElement link = driver.findElement(By.linkText("Help"));
		// Click Help to open a child window
		link.click();
		// Get all currently opened window IDs
		Set<String> windows = driver.getWindowHandles();
		 // Print all window IDs
		System.out.println(windows);
		Thread.sleep(2000);
		// Convert Set into an Object array
		Object[] all_windows = windows.toArray();
		// Store parent and child window IDs
		String parent = all_windows[0].toString();
		String child = all_windows[1].toString();
		// Switch Selenium control to the child window
		driver.switchTo().window(child);
		Thread.sleep(2000);
		// Get and print the child window title
		System.out.println(driver.getTitle());
		 // Store expected and actual window titles
		String expected = "Google Account Help";
		String actual = driver.getTitle();
		// Compare expected and actual titles
		if (expected.equals(actual))
		{
			System.out.println("Title is matching "+expected+" "+actual);;
			driver.close();
		}
		else
		{
			System.out.println("Title is not matching "+expected+" "+actual);
			driver.close();
		}
		Thread.sleep(2000);
		// Switch Selenium control back to the parent window
		driver.switchTo().window(parent);
		Thread.sleep(2000);
		// Click the language drop down
		driver.findElement(By.className("VfPpkd-aPP78e")).click();
		Thread.sleep(2000);
		// Find all language options inside the dropdown
		List<WebElement> listbox = driver.findElements(By.cssSelector("ul[role='listbox'] li"));
		 // Print the total number of language options
		System.out.println(listbox.size());
		// Print each language option
		for (WebElement each : listbox) {
			System.out.println(each.getText());
		}
		// Close all browser windows and end the WebDriver session
		driver.quit();

	}

}
