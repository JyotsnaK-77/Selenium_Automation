package nov19th_webtable_iframe_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Print_All_Table_Values {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.rediff.com");
		Thread.sleep(3000);
		// Identify Money category
		WebElement category = driver.findElement(By.linkText("Money"));
		// Identify the required sub menu link
		WebElement list = driver.findElement(By.cssSelector("div.nowrap a:nth-child(3)"));
		// Create Actions class object
		Actions act = new Actions(driver);
		// Move mouse pointer over Money category
		act.moveToElement(category).perform();
		Thread.sleep(2000);
		// Move to sub menu and click the required link
		act.moveToElement(list).click().perform();
		Thread.sleep(2000);
		 // Identify the web table body
		WebElement webtable = driver.findElement(By.cssSelector("table.dataTable tbody"));
		// Find all rows present inside the table
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		// Print the total number of rows
		System.out.println("Number of rows "+rows.size());
		// Identify all table headers
		List<WebElement> headers = driver.findElements(By.cssSelector("table.dataTable thead th"));
		// Iterate through each header and print its text
		for (WebElement eachheader : headers) {
			System.out.print(eachheader.getText() + "    \t\t");
		}
		 // Move to the next line after printing headers
		System.out.println();
		// Iterate through each row in the table
		for (WebElement eachrow : rows) {
			// Find all data cells present inside the current row
			List<WebElement> columns = eachrow.findElements(By.tagName("td"));
			// Iterate through each cell and print its text
			for (WebElement eachcell : columns) {
				System.out.print(eachcell.getText()+"\t");
			}
			 // Move to the next line after printing each row
			System.out.println();
		}
		// Close all browser windows
		driver.quit();
	}
}
