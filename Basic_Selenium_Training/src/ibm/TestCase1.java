package ibm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1 {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("http://automationexercise.com");
	WebElement log=driver.findElement(By.xpath("//a[@href='/login']"));
	log.click();
	WebElement name=driver.findElement(By.xpath("//input[@name='name']"));
	name.sendKeys("name is");
	WebElement email=driver.findElement(By.xpath("(//input[@name='email'])[2]"));
	email.sendKeys("sa@gmail.com");
	WebElement button=driver.findElement(By.xpath("(//button[text()='Signup']"));
	button.submit();




}
}
