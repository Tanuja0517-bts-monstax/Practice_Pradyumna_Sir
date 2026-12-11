package ibm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverWaitEg {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
		Thread.sleep(4000);
		
		WebDriverWait wu = new WebDriverWait(driver, Duration.ofSeconds(10));
		wu.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//table/tbody/tr[1]/td[3]"))));
		
		wu.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//table/tbody/tr[1]/td[1]"))));
		driver.findElement(By.xpath("//table/tbody/tr[1]/td[1]")).click();
		
		driver.findElement(By.id("deleteButton")).click();
		
		Thread.sleep(5000);
		driver.quit();
	}
}
