package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TimePage {
	 WebDriver driver;

	   
	    public TimePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//span[text()='Time']")
	    private WebElement timeMenu;

	    @FindBy(xpath = "//h6[text()='Time']")
	    private WebElement timeHeader;

	    public void clickTimeMenu() {
	        timeMenu.click();
	    }

	    public boolean isTimePageDisplayed() {
	        return timeHeader.isDisplayed();
	    }
}
