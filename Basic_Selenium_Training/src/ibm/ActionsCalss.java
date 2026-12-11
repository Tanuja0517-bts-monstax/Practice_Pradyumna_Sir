package ibm;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsCalss {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.flipkart.com/");
		WebElement ele = driver.findElement(By.xpath("//span[@class='b3wTlE']"));
		
		Actions act = new Actions(driver);
		//driver.findElement(By.xpath("//form[@class='lilxh_ header-form-search']/descendant::input[@class='nw1UBF v1zwn25']")).click();
		
		act.click(ele).perform();
		
		/*Robot r = new Robot();
		r.keyPress(KeyEvent.VK_L);
		r.keyRelease(KeyEvent.VK_L);
		r.keyPress(KeyEvent.VK_A);
		r.keyRelease(KeyEvent.VK_A);
		r.keyPress(KeyEvent.VK_M);
		r.keyRelease(KeyEvent.VK_M);
		r.keyPress(KeyEvent.VK_P);
		r.keyRelease(KeyEvent.VK_P);*/
		//act.sendKeys("sdfg").build().perform();
		//act.sendKeys("sdfg").perform();
		
		
		//WebElement ele = driver.findElement(By.xpath("(//input[@class='nw1UBF v1zwn25'])[1]"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		 List<WebElement> eles= (List<WebElement>) js.executeScript("return document.getElementsByClassName('nw1UBF v1zwn25');");
		
		 eles.get(0).sendKeys("ser");
		 
		Thread.sleep(5000);
		driver.quit();
	}
}
