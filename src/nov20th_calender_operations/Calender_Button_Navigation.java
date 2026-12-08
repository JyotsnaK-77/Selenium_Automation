package nov20th_calender_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_Button_Navigation {

	public static void main(String[] args) throws Throwable {
		// Store the required date of birth
				String dob = "15-August-2023";
				// Split DOB into date, month and year using "-"
				String temp[]=dob.split("-");
				// Store date, month and year separately
				String date = temp[0];
				String month = temp[1];
				String year = temp[2];
				WebDriver driver = new ChromeDriver();
				driver.manage().deleteAllCookies();
				driver.manage().window().maximize();
				// Navigate to jQuery UI date picker web page
				driver.navigate().to("https://jqueryui.com/datepicker/");
				Thread.sleep(2000);
				// Switch to the first iframe containing the calendar
				driver.switchTo().frame(0);
				// Click the date field to open the calendar
				driver.findElement(By.id("datepicker")).click();
				  // Get the currently displayed month
				String calmonth = driver.findElement(By.className("ui-datepicker-month")).getText();
				 // Get the currently displayed year
				String calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
				 // Check whether the displayed month and year match the required month and year
		        // Continue navigating while either month or year does not match
				while (!calyear.equals(year) || !calmonth.equalsIgnoreCase(month)) {
					// Click the Previous button to move to the previous month
					driver.findElement(By.cssSelector(".ui-icon.ui-icon-circle-triangle-w")).click();
					// Get the updated month after clicking Previous
					calmonth = driver.findElement(By.className("ui-datepicker-month")).getText();
					// Get the updated year after clicking Previous
					calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
				}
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
				String result = driver.findElement(By.cssSelector("#datepicker")).getAttribute("value");
				// Print the selected date
				System.out.println(result);
				Thread.sleep(2000);	
				// Close the browser
				driver.quit();
	}

}
