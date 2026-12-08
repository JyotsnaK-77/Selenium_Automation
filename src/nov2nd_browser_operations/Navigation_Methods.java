package nov2nd_browser_operations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_Methods {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to Google
		driver.navigate().to("https://www.google.com");
		Thread.sleep(1000);
		// Print the title of the Google page
		System.out.println("page title one: "+ driver.getTitle());
		Thread.sleep(1000);
		// Click on the Gmail link
		driver.findElement(By.xpath("//a[@aria-label='Gmail '] ")).click();
		Thread.sleep(1000);
		// Print the title of the Gmail page
		System.out.println("page title two: "+ driver.getTitle());
		Thread.sleep(1000);
		// Navigate back to the previous page (Google)
		driver.navigate().back();
		System.out.println("page title three: "+ driver.getTitle());
		Thread.sleep(1000);
		// Navigate forward to the Gmail page
		driver.navigate().forward();
		System.out.println("page title four: "+ driver.getTitle());
		Thread.sleep(1000);
		// Navigate back to Google again
		driver.navigate().back();
		System.out.println("page title five: "+ driver.getTitle());
		Thread.sleep(1000);
		//Reloads the current page
		driver.navigate().refresh();
		Thread.sleep(1000);
		// Close the browser and end the WebDriver session
		driver.quit();
	}

}
