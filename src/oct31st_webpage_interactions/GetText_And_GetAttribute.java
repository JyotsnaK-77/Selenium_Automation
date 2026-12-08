package oct31st_webpage_interactions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText_And_GetAttribute {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		Thread.sleep(5000);
		WebElement text = driver.findElement(By.partialLinkText("Forgot your passwor"));
		String actual = text.getText();
		System.out.println(actual);
		WebElement attribute = driver.findElement(By.partialLinkText("Forgot your passwor"));
		String expected = attribute.getAttribute("href");
		System.out.println(expected);
		driver.quit();	
	}

}
