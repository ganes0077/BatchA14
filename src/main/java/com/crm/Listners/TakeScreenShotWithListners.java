package com.crm.Listners;

import java.io.File;
import java.io.IOException;

import java.time.LocalDateTime;
import org.openqa.selenium.io.FileHandler ;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class TakeScreenShotWithListners implements ITestListener{

	
	public static WebDriver driver = new ChromeDriver();
	
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("onTestFailure");
		TakesScreenshot ts = (TakesScreenshot)driver ;
		String date = LocalDateTime.now().toString().replace(":", "-");
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".src\\test\\resources"+date+".png");
		try {
			org.openqa.selenium.io.FileHandler.copy(from, to);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onFinish");
	}

}
