package Assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssert {
//	@Test
//	public void main() throws InterruptedException {
//		String expected_url = "https://demowebshop.tricentis.com/";
//		WebDriver driver = new ChromeDriver() ;
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(1000);
//		String actual_url = driver.getCurrentUrl();
//		assertEquals(actual_url, expected_url);
//		System.out.println("i am in dws");
//	}
	
	

	
//	@Test
//	public void main() throws InterruptedException {
//		String expected_url = "https://demowebshop.tricentis.com/";
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(1000);
//		String actual_url = driver.getCurrentUrl();
//		assertEquals(actual_url,expected_url);
//		
//		System.out.println("i am in dws");
//		WebElement excellent  = driver.findElement(By.id("pollanswers_1"));
//		excellent.click();
//	//	assertTrue(excellent.isSelected(),"Excellent radio button is not selected");	
//		assertFalse(excellent.isSelected(),"Excellent radio button is selected");
//		System.out.println("Excellent radio button is not selected");
//	}
	
	public static WebDriver driver = new ChromeDriver();
	
	
//	@Test
//	public void main() throws InterruptedException {
//		assertNull(driver,"it doesnot contain null");
//		System.out.println("it contains null");
//		String expected_url = "https://demowebshop.tricentis.com/";
//		driver = new ChromeDriver();
//		assertNotNull(driver,"contains null");
//		System.out.println();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(1000);
//		String actual_url = driver.getCurrentUrl();
//		assertEquals(actual_url, expected_url);
//		System.out.println("i am in dws");
//		WebElement excellent = driver.findElement(By.id("pollanswers_1"));
//		excellent.click();
//		assertTrue(excellent.isSelected(),"Excellent radio button is not selected");	
//		assertFalse(excellent.isSelected(),"Excellent radio button is selected");
//		System.out.println("Excellent radio button is not selected");
//		
//	}
	
	
}
                 