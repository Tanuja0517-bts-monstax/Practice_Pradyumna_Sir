package ibm;

import java.io.File;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WindowDemo {
	private static final File File = null;

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.flipkart.com/");
		String parent = driver.getWindowHandle();

		driver.findElement(By.xpath("//input[@name='q']")).clear();
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("bottle", Keys.ENTER);
		driver.findElement(By.xpath("//div[@class=\'_1psv1zeb9 _1psv1ze0 _1psv1ze29 _1psv1ze90 _7dzyg24v\']"));

		Set<String> all = driver.getWindowHandles();

		for (String current : all) {
			if (!(current.equals(parent))) {
				driver.switchTo().window(current);
				break;
			}
		}
		Thread.sleep(3000);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File abc = ts.getScreenshotAs(OutputType.FILE);
		File xyz = new File("C:/Users/User/git/Practice_Pradyumna_Sir/Basic_Selenium_Training/screenShot/asd.png");
		FileHandler.copy(abc, xyz);

		Thread.sleep(3000);
		driver.close();
		driver.switchTo().window(parent);
		driver.findElement(By.xpath("//input[@name='q']")).clear();
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("toys", Keys.ENTER);
	}
}
