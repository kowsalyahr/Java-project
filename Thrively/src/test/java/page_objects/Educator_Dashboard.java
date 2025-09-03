package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Educator_Dashboard extends Base_Class{

	
	
	

	public Educator_Dashboard(WebDriver driver) {
        super(driver); // calls the Base_Class constructor
    }

	@FindBy(css ="sameline valignmiddle wh30 fill-gray-light pointer")
	WebElement logofflink;
	
	
	public void setlogofflink()
	{
		waitForVisibility(logofflink);
		waitForClickability(logofflink);
		logofflink.click();
	}
	
	
}
