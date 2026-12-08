package nov3rd_listbox_operations;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox_Properties_2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to the registration page
		driver.navigate().to("https://qa-practice.netlify.app/register");
		// Locate the country drop down using its ID and create a Select object
		Select country = new Select(driver.findElement(By.id("countries_dropdown_menu")));
		// Check whether the drop down allows multiple selections
		System.out.println(country.isMultiple());
		Thread.sleep(1000);
		// Retrieve all drop down options and store them in a List
		List<WebElement> options = country.getOptions();
		Thread.sleep(1000);
		// Count and print the total number of drop down options
		System.out.println(options.size());
		Thread.sleep(1000);
		// Retrieve and print the visible text of each drop down option
		for (WebElement each : options) {
			System.out.println(each.getText());
		}
		driver.quit();
	}

}
