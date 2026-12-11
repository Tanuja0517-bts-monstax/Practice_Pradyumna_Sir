package sorting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class StringCheck {
	public static void main(String[] args) {
		String s1 ="Java";
		String s2 = "Java";
		String s3 = new String("Java");
		System.out.println(s1 == s2);
		System.out.println(s2 == s3);
		System.out.println(s3 == s1);
		
	}
}
