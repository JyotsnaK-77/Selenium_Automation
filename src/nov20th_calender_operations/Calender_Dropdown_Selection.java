package nov20th_calender_operations;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Calender_Dropdown_Selection {

	public static void main(String[] args) throws Throwable {
		// Store the required date of birth
		String dob = "15-08-1947";
		// Split DOB into date, month and year using "-"
		String temp[]=dob.split("-");
		// Store date, month and year separately
		String date = temp[0];
		String month = temp[1];
		String year = temp[2];
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://flights.qedgetech.com/");
		Thread.sleep(2000);
		// Create Actions class object
		Actions act = new Actions(driver);
		// Identify Register link
		WebElement register = driver.findElement(By.linkText("Register"));
		// Move to Register link and click
		act.moveToElement(register).click().perform();
		Thread.sleep(2000);
	    // Identify calendar input field
		WebElement calendar = driver.findElement(By.cssSelector("input[id = 'popupDatepicker']"));
		// Click the calendar field to open date picker
		act.moveToElement(calendar).click().perform();
		Thread.sleep(1000);
		// Select year from year drop down using visible text
		new Select(driver.findElement(By.cssSelector("select[class = 'ui-datepicker-year']"))).selectByVisibleText(year);
		Thread.sleep(1000);
		// Select month using its HTML value (7 represents August)
		new Select(driver.findElement(By.cssSelector(".ui-datepicker-month"))).selectByValue("7");
		Thread.sleep(1000);
		// Store the calendar table body in WebElement
		WebElement webtable = driver.findElement(By.cssSelector("table.ui-datepicker-calendar tbody"));
		// Find all rows present in the calendar table
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		// Iterate through all calendar rows
		for (WebElement eachrow : rows) {
			// Find all date cells in the current row
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			// Iterate through all date cells
			for (WebElement eachcell : cols) {
				 // Check whether the cell text matches the required date
				if(eachcell.getText().equals(date))
				{
					 // Click the matching date
					eachcell.click();
				}
				
			}
		}
		// Retrieve the selected date from the input field
		String result = driver.findElement(By.cssSelector("#popupDatepicker")).getAttribute("value");
		// Print the selected date
		System.out.println(result);
		Thread.sleep(2000);	
		// Close the browser
		driver.quit();		
	}
}
