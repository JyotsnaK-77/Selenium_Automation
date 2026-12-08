package nov4th_listbox_alert_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multi_Listbox_Selection {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("file:///Users/venkatakakani/Documents/EDUCATION/FULL%20STACK%20SOFTWARE%20TESTING%20WITH%20AI/AUTOMATION/SELENIUM/JAVA_SELENIUM%20NOTES/MultiListboxHtmlpage_lyst1793771623184.html");
		Thread.sleep(1000);
		// Locate the multi-select list box using its name and create a Select object
		Select multi = new Select(driver.findElement(By.name("multiSelection")));
		// Check whether the list box allows multiple selections
		boolean name = multi.isMultiple();
		System.out.println(name);
		Thread.sleep(1000);
		// Select options from index 0 to index 11
		for(int i=0;i<=11;i++)
		{
			multi.selectByIndex(i);
			Thread.sleep(1000);
		}	
		// Retrieve all currently selected options
		List<WebElement> options = multi.getAllSelectedOptions();
		// Print the total number of selected options
		System.out.println(options.size());
		// Print the visible text of each selected option
		for (WebElement each : options) {
			System.out.println(each.getText());
		}	
		driver.quit();
	}
}
