package ibm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrame {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");
		Thread.sleep(3000);
		
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("email")).sendKeys("asg");
		
		driver.switchTo().parentFrame();
		System.out.println("Email:"+driver.findElement(By.xpath("//p[contains(text(),'@g')]")).getText());
		driver.switchTo().parentFrame();
		driver.findElement(By.linkText("Multiple iframe")).click();
		
		Thread.sleep(5000);
		driver.quit();
	}
}
