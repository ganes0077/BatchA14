package Assertion;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BaseClass {

	public static WebDriver driver = new ChromeDriver();
	
	public static  void enter() {
		
		driver.manage().window().maximize();
		driver.get("demowebshop.tricentis.com");
	}
	
	public static void login() {
		driver.findElement(By.className("ico-login"));
		driver.findElement(By.id("Email"));
		driver.findElement(By.id("Password"));
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
	}
	
	public static void logout() {
		driver.close();
	}
}
