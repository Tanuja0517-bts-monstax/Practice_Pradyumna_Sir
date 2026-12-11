package ibm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitEg {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");

		FluentWait fu = new FluentWait(driver);
		fu.withTimeout(Duration.ofSeconds(15));
		fu.pollingEvery(Duration.ofSeconds(1));
		fu.until(ExpectedConditions.elementToBeSelected(driver.findElement(By.xpath("//table/tbody/tr[1]/td[1]"))));
		
		//driver.findElement(By.xpath("//table/tbody/tr[1]/td[1]")).click();
		
		Thread.sleep(4000);
		driver.quit();
	}
}
