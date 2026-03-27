package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	 static WebDriver driver = new ChromeDriver();
	
	public static void enterPage() {
		// TODO Auto-generated method stub
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	public static void login() {
		//driver.
	}
	
	public static void logout() {
		driver.close();
	}

}
