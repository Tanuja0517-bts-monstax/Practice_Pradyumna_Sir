package ibm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavascriptPopup {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		String item = "APPLEIPhone";
		driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
	/*	driver.findElement(By.xpath("//td[.='"+item+"']/preceding-sibling::td/input")).click();
		driver.findElement(By.id("deleteButton")).click();
		
		Thread.sleep(3000);
		
		Alert alt = driver.switchTo().alert();
		System.out.println("Alert msg:"+ alt.getText());
		alt.accept();*/
		
		driver.findElement(By.linkText("Prompt")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//td[text()='"+item+"']/preceding-sibling::td/input")).click();
		driver.findElement(By.id("deleteButton")).click();
		
		driver.switchTo().alert().sendKeys("sdg");
		Thread.sleep(4000);
		//System.out.println(alt.getText());
		
		Thread.sleep(3000);
		driver.quit();
	}
}
