package nov10th_multiple_windows;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_Windows_Handling {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://accounts.google.com");
		   // Get parent window ID
		String parent_id = driver.getWindowHandle();
		System.out.println("parent id is "+parent_id);
		 // Get parent window title
		String parent_title = driver.getTitle();
		System.out.println("parent title is "+parent_title);
		Thread.sleep(2000);
		// Click Help link (opens child window)
		driver.findElement(By.linkText("Help")).click();
		Thread.sleep(3000);
		// Switch back to parent window
		driver.switchTo().window(parent_id);
		Thread.sleep(2000);
		// Click Privacy link (opens child window)
		driver.findElement(By.linkText("Privacy")).click();
		Thread.sleep(3000);
		 // Switch back to parent window
		driver.switchTo().window(parent_id);
		Thread.sleep(2000);
		 // Click Terms link (opens child window)
		driver.findElement(By.linkText("Terms")).click();
		Thread.sleep(3000);
		 // Get all window IDs including parent window
		Set<String> windows = driver.getWindowHandles();
		System.out.println(windows);
		// Iterate through all window IDs
		for (String each : windows) {
			// Check whether the window is not the parent
			if(!each.equals(parent_id)) {
				 // Switch to child window
			driver.switchTo().window(each);
			Thread.sleep(2000);
			// Print child window title
			System.out.println(driver.getTitle());
			 // Close current child window
			driver.close();
		}
	  }
		// Switch back to parent window
		driver.switchTo().window(parent_id);
		Thread.sleep(3000);
		// Enter email in parent window
		driver.findElement(By.id("identifierId")).sendKeys("Joy@gmail.com");
		Thread.sleep(3000);
		// Close all browser windows and end WebDriver session
		driver.quit();
}
	
}


