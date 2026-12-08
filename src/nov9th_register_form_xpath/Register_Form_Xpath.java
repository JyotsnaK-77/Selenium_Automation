package nov9th_register_form_xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Register_Form_Xpath {

		public static void main(String[] args) throws Throwable{
			WebDriver driver = new ChromeDriver();
			 // Delete all browser cookies
			driver.manage().deleteAllCookies();
			// Maximize the browser window
			driver.manage().window().maximize();
			// Open the Register Form web page
			driver.navigate().to("https://qa-automation-practice.netlify.app/register");
			Thread.sleep(2000);
			 // Identify the Register Form using its ID.
	        // Use following::input to locate input elements that follow
	        // the elements considered within the form.
	        // [1] specifies the first matching position.
			driver.findElement(By.xpath("//form[@id='registerForm']//following::input[1]")).sendKeys("Joy");
			Thread.sleep(1000);
			// [2] specifies the second matching position.
			driver.findElement(By.xpath("//form[@id='registerForm']//following::input[2]")).sendKeys("Blessie");
			Thread.sleep(1000);
			 // [3] specifies the third matching position.
			driver.findElement(By.xpath("//form[@id='registerForm']//following::input[3]")).sendKeys("9876543210");
			Thread.sleep(1000);
			 // Locate the Country drop down using following::select.
	        // Select the country using its index position (66).
			new Select(driver.findElement(By.xpath("//form[@id='registerForm']//following::select"))).selectByIndex(66);
			Thread.sleep(1000);
			// [4] specifies the fourth matching input position.
			driver.findElement(By.xpath("//form[@id='registerForm']//following::input[4]")).sendKeys("Joy@gmail.com");
			Thread.sleep(1000);
			// [5] specifies the fifth matching input position.
			driver.findElement(By.xpath("//form[@id='registerForm']//following::input[5]")).sendKeys("Joy");
			Thread.sleep(1000);
			// Locate and click the Register button.
			driver.findElement(By.xpath("//form[@id='registerForm']//following::button")).click();
			Thread.sleep(1000);
			// Close the browser
			driver.quit();
		}


}
