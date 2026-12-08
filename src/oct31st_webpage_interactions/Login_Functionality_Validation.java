package oct31st_webpage_interactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_Functionality_Validation {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		Thread.sleep(1000);
		WebElement username = driver.findElement(By.xpath("//input[@id='txtUsername']"));
		username.clear();
		username.sendKeys("Admin");
		System.out.println(username.getAttribute("value"));
		Thread.sleep(1000);
		WebElement password = driver.findElement(By.xpath("//input[@id='txtPassword']"));
		password.clear();
		password.sendKeys("Qedge123!@#");
		System.out.println(password.getAttribute("value"));
		Thread.sleep(1000);
		WebElement login = driver.findElement(By.xpath("//input[@id='btnLogin']"));
		login.submit();
		Thread.sleep(3000);
		String actual = driver.getCurrentUrl();
		String expected = "dashboard";
		if(actual.endsWith(expected))
		{
			System.out.println("URL ends with "+expected+ "  "+actual+"");
			
		}
		else 
		{
			WebElement invalid = driver.findElement(By.xpath("//span[@id='spanMessage']"));
			String error = invalid.getText();
			System.out.println(error);
		}
		driver.quit();
	}

}
