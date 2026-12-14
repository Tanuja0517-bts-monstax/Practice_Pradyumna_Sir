package seleniumScripts;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindows {
	public static void main(String[] args) throws Exception  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.flipkart.com/");
		
		driver.findElement(By.xpath("//input[@value='search']/preceding-sibling::div/input[@title='Search for Products, Brands and More']")).clear();
		driver.findElement(By.xpath("//input[@value='search']/preceding-sibling::div/input[@title='Search for Products, Brands and More']")).sendKeys("Samsung 5g",Keys.ENTER);
		
		driver.findElement(By.xpath("//div[@class='RG5Slk']")).click();
		Set<String> wins = driver.getWindowHandles();
		
		
		for(String win : wins) {
			driver.switchTo().window(win);
			System.out.println(driver.getTitle());
		}
		
//		System.out.println("After title:"+driver.getTitle()+" after wid:"+driver.getWindowHandle());
//		WebElement ele = driver.findElement(By.xpath("//a[@class='_1psv1zeb9 _1o6mltlk4 _7dzyg20 _1psv1ze9r _1psv1ze7i _1psv1ze2u _1psv1ze53 _1o6mltlgv _1o6mltlbu _1o6mltl1s _1o6mltl6t']"));
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click();", ele);
//		
		
		Thread.sleep(5000);
		//driver.quit();
		
	}
}
