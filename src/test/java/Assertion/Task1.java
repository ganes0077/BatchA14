package Assertion;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class Task1 extends BaseClass{

	@Test
	public void main() {
		enter();
		login();
		 WebElement excellent = driver.findElement(By.xpath("//input[@id=\"pollanswers-1\"]"));
		 excellent.click();
		WebElement good = driver.findElement(By.xpath("//input[@id=\"pollanswers-2\"]"));
		good.click();
		WebElement poor = driver.findElement(By.xpath("//input[@id=\"pollanswers-3\"]"));
		poor.click();
		WebElement veryBad = driver.findElement(By.xpath("//input[@id=\"pollanswers-4\"]"));
		veryBad.click();
		
		assertTrue(excellent.isSelected(),"is not selected");
		
		assertTrue(good.isSelected(),"is not selected");
		
		assertTrue(poor.isSelected(),"is not selected");
		
		assertTrue(veryBad.isSelected(),"is not selected");
	
		
		logout();
	}
}
