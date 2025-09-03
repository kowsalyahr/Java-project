package page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.epam.healenium.SelfHealingDriver;

public class Parent_Registration_page extends Base_Class {

	public Parent_Registration_page(WebDriver driver) {
        super(driver); // calls the Base_Class constructor
    }
	
	
	@FindBy(id ="tId-parent-sign-up")
	WebElement SignUptoday;
	
    @FindBy(xpath="//input[@placeholder=\"johndoe@gmail.com\"]")
    WebElement Parentemail;
    
    @FindBy(xpath="//button[normalize-space()='Continue']")
    WebElement Continue;
   
    @FindBy(xpath="//input[@id=\"first_name\"]")
    WebElement Firstname;
    
    @FindBy(xpath="//input[@id=\"last_name\"]")
    WebElement Lastname;
    
    @FindBy(xpath="//input[@type=\"password\"]")
    WebElement Password;
    
    @FindBy(xpath="//button[normalize-space()='Create an account']")
    WebElement create_an_account;
    
    @FindBy(xpath="//input[@id='name']")
	WebElement nickname;
	
	@FindBy(xpath="//select[@formcontrolname=\"age\"]")
	WebElement select_agedropdown;
	
	
	@FindBy(xpath="//option[@value=\"6\"]")
	WebElement selectage;
	
	@FindBy(xpath="//input[@placeholder='Promo Code (Optional)']")
    WebElement Enterpormorcode;
	
	@FindBy(xpath="//button[normalize-space()='Apply']")
	WebElement Prmocodeapply;
	
	@FindBy(xpath="//button[normalize-space()='Place Order']")
	WebElement placeorder;
	
	
	@FindBy(xpath="//input[@placeholder='Email/Username']")
	WebElement childusername;
	
	
	@FindBy(xpath="//button[normalize-space()='Add Child']")
	WebElement addchild;
	
	@FindBy(xpath="//button[normalize-space()='Go to checkout']")
	WebElement gocheckout;
	
	
	
	public void setsignuptoday()
	{
		
		SignUptoday.click();
		
	}
	
	public void setParentemail(String email)
	{
		
		Parentemail.sendKeys(email);
		
		
	}
	
	public void setcontinuebutton()
	{
		
		wait.until(ExpectedConditions.elementToBeClickable(Continue));
		Continue.click();
		
		
	}
	
	
	public void setFirstname(String firstname)
	{
		Firstname.sendKeys(firstname);	
		
	}
	
	
	
	public void setlastname(String lastname)
	{
		
		Lastname.sendKeys(lastname);
	}
	
	
	
	public void setpassword(String password)
	{
	
		Password.sendKeys(password);
	}
	
	
	public void setCreateParentAccount() {
	  
	    create_an_account.click();
	}

	
	
	public void setnickname(String Nickname)
	{
		waitForVisibility(nickname);
		nickname.sendKeys(Nickname);
		
	}
	
	public void setslect_agedropdown()
	{
		select_agedropdown.click();
		
		
	}
	
	public void setselectage()
	{
		
		selectage.click();
		
		
	}
	
	
	public void setEnterpormorcode(String promocode)
	{
		
		Enterpormorcode.sendKeys(promocode);
	}
	
	public void setPrmocodeapply()
	
	{
		Prmocodeapply.click();
		
		
	}
	
	public void setplaceorder() {
			
		placeorder.click();
	}
	
	public void setchildusername(String username)
	{
		
		
		childusername.sendKeys(username);
		
	}
	
	
	public void setaddchild()
	
	{
		addchild.click();
	}
	
	
	public void setgocheckout()
	{
		gocheckout.click();
		
	}
		
}
