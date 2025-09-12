package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class Login_Page extends Base_Class{

	public Login_Page(WebDriver driver) {
        super(driver); // calls the Base_Class constructor
    }
	

	
	@FindBy(xpath="//input[@placeholder='Email or Username']")
	WebElement LoginUsername;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement Password;

	
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement Loginbutton;
	
	
	
	
	
	
	
	public void setEmailusername(String username){
		
		LoginUsername.sendKeys(username);
		
	}
	
	public void setPassword(String pwd) {
		Password.sendKeys(pwd);
		
		
	}
	
	public void setlogin()
	{
		Loginbutton.click();
		
	}
	
	
	
	
	
	
	
}
