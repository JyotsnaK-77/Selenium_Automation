package nov18th_webtable_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Cell_Data_Operations {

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
		 // Get all cells from the eighth row (index 7)
		List<WebElement> columns = rows.get(7).findElements(By.tagName("td"));
		 // Retrieve text from the first cell
		String cell1 = columns.get(0).getText();
		  // Retrieve text from the second cell
		String cell2 = columns.get(1).getText();
		// Print the retrieved data from both cells
		System.out.println(cell1+"    "+cell2);
		Thread.sleep(2000);
		driver.quit();
		

	}

}
