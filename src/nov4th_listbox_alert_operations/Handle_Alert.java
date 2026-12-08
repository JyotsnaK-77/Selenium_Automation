package nov4th_listbox_alert_operations;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Alert {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		// Navigate to the Rediff login page
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(2000);
		// Locate the login button using its name and store it in a WebElement
		WebElement login = driver.findElement(By.name("proceed"));
		login.click();
		Thread.sleep(2000);
		// Switch from the web page to the alert dialog
		Alert alert = driver.switchTo().alert();
		// Retrieve and print the alert message
		System.out.println(alert.getText());
		Thread.sleep(2000);
		// Accept the alert by clicking OK
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		driver.quit();
	}
}
