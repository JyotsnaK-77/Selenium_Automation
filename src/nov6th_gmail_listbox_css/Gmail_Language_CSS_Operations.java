package nov6th_gmail_listbox_css;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Gmail_Language_CSS_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		 // Navigate to the Google Accounts page
		driver.navigate().to("https://accounts.google.com");
		 // Click on the language drop down
		driver.findElement(By.xpath("//div[@role='combobox']//div")).click();
		Thread.sleep(3000);
		// Select the 20th language using CSS Selector
		driver.findElement(By.cssSelector("ul[role=\"listbox\"]>li:nth-child(20)")).click();
		Thread.sleep(3000);
		 // Click on the language drop down again
		driver.findElement(By.xpath("//div[@role='combobox']//div")).click();
		Thread.sleep(3000);
		 // Select the 30th language using CSS Selector
		driver.findElement(By.cssSelector("ul[role=\"listbox\"]>li:nth-child(30)")).click();
		Thread.sleep(3000);
		// Click on the language drop down to open the list box
		driver.findElement(By.xpath("//div[@role='combobox']//div")).click();
		// Locate all language names using CSS Selector
        // Language text is present inside li > span > span
		List<WebElement> options = driver.findElements(By.cssSelector("ul[role='listbox']>li>span>span"));
		 // Print the total number of languages
		System.out.println("The languages available are "+options.size());
		// Print all the available language names
		for (WebElement each : options) {
			System.out.println(each.getText());
		}
		driver.quit();
	}

}
