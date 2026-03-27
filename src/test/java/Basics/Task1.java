package Basics;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Task1 extends BaseClass{

	@Test
	public void main() {
		enterPage();
		login();
		driver.findElement(By.xpath("//input[@id=\"pollanswers-1\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"pollanswers-2\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"pollanswers-3\"]")).click();
		driver.findElement(By.xpath("//input[@id=\"pollanswers-2\"]")).click();
		
		logout();
	}
}