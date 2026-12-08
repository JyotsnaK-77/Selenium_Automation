package nov18th_webtable_operations;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Specific_Row_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to Rediff website
		driver.navigate().to("https://www.rediff.com");
		Thread.sleep(4000);
		// Create an object for Actions class
		Actions act = new Actions(driver);
		// Identify the Money link using LinkText
		WebElement  category = driver.findElement(By.linkText("Money"));
		// Move the mouse pointer over the Money link
		act.moveToElement(category).perform();
		Thread.sleep(3000);
		// Identify and click the third link (Forex) from the drop down
		WebElement list = driver.findElement(By.cssSelector("div.nowrap a:nth-child(3)"));
		act.moveToElement(list).click().perform();
		Thread.sleep(2000);
		// Identify the first cell of the seventh row
		WebElement firstcell = driver.findElement(By.cssSelector("table.dataTable tbody tr:nth-child(7) td:first-child"));
		 // Print the text of the first cell
		System.out.println(firstcell.getText());
		// Identify the last cell of the seventh row
		WebElement lastcell = driver.findElement(By.cssSelector("table.dataTable tbody tr:nth-child(7) td:last-child"));
		// Print the text of the last cell
		System.out.println(lastcell.getText());
		driver.quit();
	}

}
