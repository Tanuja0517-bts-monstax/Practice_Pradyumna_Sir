package ibm;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoWebShopLogin {
	public static void main(String[] args) throws AWTException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com");
		
		
		WebElement log=driver.findElement(By.xpath("//a[text()='Log in']"));
		
		 
		// webElement by xpath
		/* 
		 log.click();
		 
		// email.sendKeys("sid@gmail.com");
		
		// pass.sendKeys("Tansda",Keys.ENTER);*/
		 
		 //web Action
	/*	 Actions a=new Actions(driver);
		a.click(log).perform();
		WebElement email=driver.findElement(By.id("Email"));
		 WebElement pass=driver.findElement(By.id("Password"));
		 
		a.sendKeys(email,"sadsdv").perform();
		a.click(pass).perform();
		a.sendKeys(pass, "jiiuh").perform(); 			*/
	
		
		
		// Java Script
	/*	JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", log);
	
		
		
		//js.executeScript("document.getElementById('Email').value='hhuggui'");
		//js.executeScript("document.getElementById('Password').value='hhuggui'");
		WebElement email=driver.findElement(By.id("Email"));
		js.executeScript("arguments[0].value='sdvgdg'",email);
		 WebElement pass=driver.findElement(By.id("Password"));
		js.executeScript("arguments[0].value='hghiu'",pass);         */
		
		
		
		//ROBOT CLASS
		
		log.click();
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_L);
		r.keyRelease(KeyEvent.VK_L);
	}
}
