package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage {

    WebDriver driver;

    // Constructor
    public LeavePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);  
    }

    
    public LeavePage(Object driver2) {
		
	}


	@FindBy(xpath = "//span[text()='Leave']")
    WebElement leaveMenu;

  
    public void clickLeaveMenu() {
        leaveMenu.click();
    }

   
    public boolean isLeavePageDisplayed() {
        return driver.getCurrentUrl().contains("leave");
    }
}