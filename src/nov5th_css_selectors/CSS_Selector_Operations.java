package nov5th_css_selectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS_Selector_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver =new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("div#divUsername>input")).sendKeys("Admin");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("div#divPassword>input")).sendKeys("Qedge123!@#");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("div#divLoginButton>input")).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.quit();
	}
}
