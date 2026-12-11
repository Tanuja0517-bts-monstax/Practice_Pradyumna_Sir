package encapsulation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InstaDriver {
	public static void main(String[] args) {
		WebDriver driver=null;
		Instagram insta=new Instagram("tanuja","tanuja@123","hii tanuja here");
		
		String un=insta.getUsername();
		String pass=insta.getPassword("tanuja@123");
		String bio=insta.getBio();
		
		System.out.println("Un:"+insta.getUsername()+" Password:"+insta.getPassword("tanuja@123")+" bio:"+insta.getBio());
		
		insta.setUsername(un, "sujata");
		
		System.out.println("Un:"+insta.getUsername()+" Password:"+insta.getPassword("tanuja@123")+" bio:"+insta.getBio());
		insta.setPassword(pass, "Tanuja");
		
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(15) );
		insta.getM1();
	}
}
