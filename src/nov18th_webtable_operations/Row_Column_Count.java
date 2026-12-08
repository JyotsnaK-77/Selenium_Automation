package nov18th_webtable_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Row_Column_Count {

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
		// Identify the WebTable using its class name
		WebElement webtable = driver.findElement(By.className("dataTable"));
		// Get all rows present inside the WebTable
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		// Iterate through each row, starting from index 1
		for(int i=1;i<rows.size();i++) {
		// Get all cells present inside the current row
		List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));
		// Print the row number and number of cells in that row
		System.out.println("Row no " + i + " Cell no " + columns.size());
		}
		Thread.sleep(2000);
		 // Close the browser
		driver.quit();
	}
}
