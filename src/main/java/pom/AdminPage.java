package pom;

public class AdminPage {

	  WebDriver driver;

	   
	    public AdminPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//span[text()='Admin']")
	    private WebElement adminMenu;

	    @FindBy(xpath = "//h6[text()='Admin']")
	    private WebElement adminHeader;

	    public void clickAdminMenu() {
	        adminMenu.click();
	    }

	    public boolean isAdminPageDisplayed() {
	        return adminHeader.isDisplayed();
	    }
	}
