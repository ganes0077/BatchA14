package com.crm.task;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class OrangeHrm {

	@Test
	public void orangeHrm() throws InterruptedException {
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		driver.findElement(By.xpath("//a[@//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']")).click();
 		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
//		driver.findElement(By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]")).click();
		
//		Actions act = new Actions(driver);
//		act.keyDown(Keys.ARROW_DOWN).perform();
//		act.keyDown(Keys.ENTER).perform();
//		
//		
//		driver.findElement(By.xpath("//input[@placeholder=\"Type for hints...\"]")).sendKeys("john");
//		Thread.sleep(4000);
//		
//		act.keyDown(Keys.ARROW_DOWN).perform() ;
//		act.keyDown(Keys.ENTER).perform(); 
//		
//		driver.findElement(By.xpath("(//div[@class='oxd-select-text--after'])[2]")).click();
//		
//		act.keyDown(Keys.ARROW_DOWN).perform();
//		act.keyDown(Keys.ENTER).perform();
//		
//		driver.findElement(By.xpath("(//input[@class=\"oxd-input oxd-input--active\"])[2]")).sendKeys("");
//		
//		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]")).sendKeys("ganesh123");
//		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[4]")).sendKeys("ganesh123");
//		
//		
//		driver.findElement(By.xpath("class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"")).click();
//		
//	//    WebElement list = driver.findElement(By.xpath("//div[@class='oxd-table-cell oxd-padding-cell']"));
//		
//		ArrayList<WebElement> ele = null   ;
//		
//		for (int i = 0; i < 126; i++) {
//			ele = (ArrayList<WebElement>) driver.findElement(By.xpath("(//div[@class='oxd-table-cell oxd-padding-cell'])["+i+"]"));
//		}
//		
//		Scanner sc = new Scanner(System.in);
//		
//		Object actual =sc.nextLine();
//		
//		for (Object webElement : ele) {
//		
//			if (actual.equals(webElement)) {
//				System.out.println("Present");
//			}
//		}
		
	}
}
