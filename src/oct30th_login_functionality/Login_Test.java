package oct30th_login_functionality;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_Test {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		Thread.sleep(3000);
		// Locate the user name text box using its ID
		WebElement username = driver.findElement(By.id("txtUsername"));
		// Enter the user name into the text box
		username.sendKeys("Admin");
		Thread.sleep(2000);
		// Locate the password text box using its ID
		WebElement password = driver.findElement(By.id("txtPassword"));
		// Enter the password into the text box
		password.sendKeys("Qedge123!@#");
		Thread.sleep(2000);
		// Locate the Login button using its ID and submit the login form
		driver.findElement(By.id("btnLogin")).submit();
		Thread.sleep(5000);
		driver.quit();
		
		
		

	}

}
