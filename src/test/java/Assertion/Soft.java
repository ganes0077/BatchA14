package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft {
	
	WebDriver driver = null ;
		@Test
	public void main() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		 
	
		soft.assertNull(driver,"it doesnot contain null");
		System.out.println("it contains null");
		String expected_url = "demowebshop.tricentis.com";
		
		driver = new ChromeDriver(); 
		soft.assertNotNull();
	}
	
}
