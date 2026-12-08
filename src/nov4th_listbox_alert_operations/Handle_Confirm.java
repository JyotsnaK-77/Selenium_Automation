package nov4th_listbox_alert_operations;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Confirm {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://flights.qedgetech.com");
		Thread.sleep(1000);
		driver.findElement(By.name("email")).sendKeys("ranga@qedgetech.com");
		Thread.sleep(1000);
		driver.findElement(By.name("password")).sendKeys("admin123");
		Thread.sleep(1000);
		// Click the login button using its XPath
		driver.findElement(By.xpath("/html/body/div/div[2]/div/div/form/div[3]/div[2]/button")).click();
		Thread.sleep(1000);
		// Click the Flight Bookings link
		driver.findElement(By.xpath("//a[normalize-space()='Flight Bookings']")).click();
		Thread.sleep(1000);
		// Click the Delete link
		driver.findElement(By.xpath("//a[normalize-space()='Delete']")).click();
		Thread.sleep(1000);
		// Switch from the web page to the alert dialog
		Alert alert = driver.switchTo().alert();
		// Retrieve the alert message and store it in a String variable
		String message = alert.getText();
		System.out.println(message);
		Thread.sleep(1000);
		// Dismiss the confirmation alert by clicking Cancel
		driver.switchTo().alert().dismiss();
		Thread.sleep(1000);
		driver.quit();
	}

}
