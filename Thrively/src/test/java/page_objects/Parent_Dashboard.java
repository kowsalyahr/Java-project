package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.epam.healenium.SelfHealingDriver;

public class Parent_Dashboard extends Base_Class{

	public Parent_Dashboard(WebDriver driver) {
        super(driver); // calls the Base_Class constructor
    }

	@FindBy(xpath="//button[@type=\"button\"]")
	WebElement verifybutton;
	
	
	@FindBy(xpath="//p[@class='f14 fw5 fc-71 mt15 mb0 text-center pointer']")
	WebElement dolater;
	
	
	@FindBy(xpath="//button[normalize-space()='Continue to dashboard']")
	WebElement continuetodashboard;
	
	
	@FindBy(xpath="//button[normalize-space()='Add child now']")
	WebElement Addchilnow;
	
	
	@FindBy(xpath="//input[@formcontrolname=\"profile_code\"]")
	WebElement Enterchildinvitecode;
	
	@FindBy(xpath="//div[@class=\"dist-nav-avt parent-nav-avt parent-profile-dropdown\"]")
	WebElement Parentlogoff;
	
	
	public void setverifybutton()
	{
		
		verifybutton.click();
		
		
	}
	public void setdolater()
	{
		dolater.click();
		
	}
	 
	public void setcontinuetodashboard()
	{
			
		continuetodashboard.click();
		
	}
	
	public void setAddchilnow()
	{
		Addchilnow.click();
		
	}
	
	public void setEnterchildinvitecode(String invitecode)
	{
		waitForVisibility(Enterchildinvitecode);
		Enterchildinvitecode.sendKeys(invitecode);
	}
	
	
	public void setparentlogoff()
	
	{
		
		Parentlogoff.click();
	}
	
	
}
