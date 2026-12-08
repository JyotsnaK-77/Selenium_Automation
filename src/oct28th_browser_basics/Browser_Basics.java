//defines the package.
package oct28th_browser_basics;
//imports the WebDriver interface.
import org.openqa.selenium.WebDriver;
//imports the Chrome browser driver.
import org.openqa.selenium.chrome.ChromeDriver;
//defines the class.
public class Browser_Basics {
//the main method where execution begins.
	public static void main(String[] args) throws Throwable {
		//launches a Chrome browser.
		WebDriver driver=new ChromeDriver();
		//maximizes the browser window.
		driver.manage().window().maximize();
		//deletes the browser's cookies for the current WebDriver session.
		driver.manage().deleteAllCookies();
		//opens The Chosen website.
		driver.get("https://watch.thechosen.tv");
		//pauses execution for 7 seconds.
		Thread.sleep(7000);
		//closes the browser and ends the WebDriver session.
		driver.quit();	

	}

}
