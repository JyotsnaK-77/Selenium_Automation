package nov6th_gmail_listbox_css;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basic_Operations {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("http://orangehrm.qedgetech.com");
		Thread.sleep(1000);
		List<WebElement> inputs = driver.findElements(By.cssSelector("form#frmLogin>div>input"));
		inputs.get(0).sendKeys("Admin");
		Thread.sleep(1000);
		inputs.get(1).sendKeys("Qedge123!@#");
		Thread.sleep(1000);
		inputs.get(2).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		driver.quit();
	}

		//***************************************************************************************************
		
//
//	public static void main(String[] args) throws Throwable {
//			WebDriver driver = new ChromeDriver();
//			driver.manage().deleteAllCookies();
//			driver.manage().window().maximize();
//			driver.navigate().to("http://webapp.qedgetech.com/login.php");
//			Thread.sleep(2000);
//			List<WebElement> inputs = driver.findElements(By.cssSelector("form#flogin div.col-sm-8 input"));
//			inputs.get(0).clear();
//			Thread.sleep(1000);
//			inputs.get(0).sendKeys("admin");
//			inputs.get(1).clear();
//			Thread.sleep(1000);
//			inputs.get(1).sendKeys("master");
//			Thread.sleep(1000);
//			driver.findElement(By.cssSelector("button#btnsubmit")).submit();
//			Thread.sleep(2000);
//			driver.quit();
//
//	}

}
