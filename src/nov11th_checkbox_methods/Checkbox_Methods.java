package nov11th_checkbox_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_Methods {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.google.com");
		Thread.sleep(2000);
		// Check whether the Gmail link is enabled
		boolean enabled = driver.findElement(By.linkText("Gmail")).isEnabled();
		// Print the enabled status (true or false)
		System.out.println("Gmail link is enabled "+enabled);
		Thread.sleep(2000);
		// Check whether the Gmail link is displayed (visible)
		boolean displayed = driver.findElement(By.linkText("Gmail")).isDisplayed();
		// Print the displayed status (true or false)
		System.out.println(displayed);
		Thread.sleep(2000);
		// Try to find the Demo link and check whether it is displayed
		try
		{
		if(driver.findElement(By.linkText("Demo")).isDisplayed())
		{
			 // Execute if the Demo link is found and displayed
			System.out.println("Demo Link is displayed");
		}
		}
		// Catch the exception if the Demo link cannot be found
		catch(Throwable t)
		{
			// Print a custom message
			System.out.println("Demo Link not displayed");
			// Print the exception message
			System.out.println(t.getMessage());
		}
		// Close the browser and end the WebDriver session
		driver.quit();
	
	}

}
