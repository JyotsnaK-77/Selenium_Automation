package oct29th_browser_validation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Title {

	public static void main(String[] args) throws Throwable {
		WebDriver driver =new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://watch.thechosen.tv");
		Thread.sleep(5000);
		// Get the actual title
		String actual=driver.getTitle();
		System.out.println(actual);
		// Store the expected title
		String expected="home | the chosen";
		// Compare expected and actual titles
		if(actual.equalsIgnoreCase(expected))
		{
			System.out.println("Title is matching "+actual+" is equal to "+expected+" "+"Test passed");
		}
		else {

			System.out.println("Title is matching "+actual+" is not equal to "+expected+" "+"Test failed");
		}
		
		driver.quit();

	}
}

