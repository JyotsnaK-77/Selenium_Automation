package nov21st_selenium_waits_screenshot;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Screenshot_With_Date_And_Time {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.navigate().to("https://qa-automation-practice.netlify.app/login");
		// Get the current system date and time
		Date date = new Date();
	    // Define the format in which date and time should appear
        // yyyy = Year, MM = Month, dd = Day
        // HH = Hours (24-hour format), mm = Minutes, ss = Seconds
		DateFormat df = new SimpleDateFormat("YYYY-MM-dd hh-mm-ss");
		// Convert the current date and time into a formatted String
		String datef = df.format(date);
		// Capture screenshot and store it temporarily in the source file
		File screen = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		// Copy the captured screenshot to the destination folder
		FileUtils.copyFile(screen, new File("./Screenshot/" + datef + "Image.png"));
		// Apply Implicit Wait with a maximum waiting time of 10 seconds
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// Create Explicit Wait with a maximum waiting time of 30 seconds
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// Wait until the email field is present and visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder^='Enter']")));
		// Enter email address
		driver.findElement(By.cssSelector("input[name='emailAddress']")).sendKeys("admin@admin.com");
		// Wait until the password field is present in the DOM
		wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name*='pass']")));
		// Enter password
		driver.findElement(By.cssSelector("input#password.form-control")).sendKeys("admin123");
		// Wait until the login button becomes clickable
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button#submitLoginBtn.btn.btn-primary")));
		// Click the login button
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		// Close the browser and end the WebDriver session
		driver.quit();		
	}
}


