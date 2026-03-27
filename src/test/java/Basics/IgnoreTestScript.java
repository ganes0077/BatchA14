package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IgnoreTestScript {

		@Test(enabled = false)
		public void rcb() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.royalchallengers.com/");
			driver.close();
		}
		
		@Test
		public void csk() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
		}
		
		@Test
		public void mi() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.mumbaiindians.com/");
			driver.close();
		}
}
