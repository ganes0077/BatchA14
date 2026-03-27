package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.crm.pom.login;

public class LoginModule {
	public void main1() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		login log = new login(driver);
//		log.username.sendKeys("Admin");
//		log.password.sendKeys("admin123");
//		log.login_button.click();
		log.username().sendKeys("Admin");
		log.password().sendKeys("admin123");
		log.loginButton().click();
	}
}
