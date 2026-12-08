package nov4th_listbox_alert_operations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multi_Listbox_Deselection {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("file:///Users/venkatakakani/Documents/EDUCATION/FULL%20STACK%20SOFTWARE%20TESTING%20WITH%20AI/AUTOMATION/SELENIUM/JAVA_SELENIUM%20NOTES/MultiListboxHtmlpage_lyst1793771623184.html");
		// Locate the multi-select list box using its name and create a Select object
		Select multi = new Select(driver.findElement(By.name("multiSelection")));
		// Check whether the list box allows multiple selections
		boolean name = multi.isMultiple();
		System.out.println(name);
		Thread.sleep(1000);
		// Select options from index 0 to index 8
		for(int i=0;i<=8;i++)
		{
			multi.selectByIndex(i);
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		// Deselect the option at index 7
		multi.deselectByIndex(7);
		Thread.sleep(1000);
		// Deselect the option whose value attribute is "red"
		multi.deselectByValue("red");
		Thread.sleep(1000);
		// Deselect the option whose visible text is "Yellow"
		multi.deselectByVisibleText("Yellow");
		Thread.sleep(1000);
		// Deselect the option whose visible text contains the specified text "Gr"
		multi.deSelectByContainsVisibleText("Gr");
		Thread.sleep(1000);
		// Deselect all selected options
		multi.deselectAll();
		Thread.sleep(1000);
		driver.quit();

	}

}
