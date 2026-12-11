package ibm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class JavascriptExecutorEg {
	public static void main(String[] args) throws Exception{
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		d.get("https://demowebshop.tricentis.com/login");
		Actions a=new Actions(d);
		WebElement  s=d.findElement(By.id("small-searchterms"));
		a.click(s).perform();
		//JavascriptExecutor js = (JavascriptExecutor) d;
	//	js.executeScript("document.getElementById('Email').value='asdasd';");
	//	js.executeScript("document.getElementBy");
		//.click();
//		window.scrollTo(x,y)
//		window.scrollBy(x,y);
//		arguments[0].scrolIntoView(true)
		Thread.sleep(5000);
		d.quit();
	}
}
