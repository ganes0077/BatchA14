package listners;

import org.testng.annotations.Test;

public class TakeScreenShot {

	
	@Test
	public void main1() {
		System.out.println("i am main1");
	}
	
	@Test()
	public void main2() {
		System.out.println(" i am main2");
	}
	
	@Test(priority = 2, dependsOnMethods = "main2")
	public void main3() {
		System.out.println("i am main3");
	}
}
