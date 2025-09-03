package page_objects;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import com.epam.healenium.SelfHealingDriver;
public class Educator_Registration_page extends Base_Class{
	
	
	public Educator_Registration_page(WebDriver driver) {
        super(driver); // calls the Base_Class constructor
    }

	@FindBy(xpath="//input[@placeholder='Email Address']")
	WebElement EmailAddress;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement Password;
	
	@FindBy(xpath="//input[@placeholder='First Name']")
	WebElement Firstname;
	@FindBy(xpath="//input[@placeholder='Last Name']")
	WebElement Lastname;
	
	@FindBy(xpath="//select[@placeholder='Select Grade']")
	WebElement Selectgrade;
	
	@FindBy(xpath="//select/option[5]")
	WebElement  gradeoptions;
	
   @FindBy(xpath="//button[normalize-space()='Sign Up for Free']")
    WebElement SignUpForfree;
   //@FindBy(xpath="//div[@class='p15 w100p f14 fw5 fc-violet lh15 text-center switchTab pointer active']")
   //WebElement USSchool;
   @FindBy(xpath = "//input[normalize-space(@placeholder)='Enter School or District Name']\n")
   WebElement EnterSchoolName;
   @FindBy(xpath="//div[normalize-space()='Wes-Del Elementary School']")
   WebElement SchoolSelect;
   @FindBy(xpath="//button[normalize-space()='Done']")
   WebElement DoneButton;
   @FindBy(xpath="//button[normalize-space()='Next']")
   WebElement NextButton;
   @FindBy(xpath="//div[@class='custom w100p']")
   WebElement selectrole;
   @FindBy(xpath="//option[4]")
   WebElement roleoptions;
   @FindBy(xpath="//input[@id='teacherInterest2']")
   WebElement teacherinterest;
   @FindBy(xpath="//button[@class='btn-prime mt20 w100p']")
   WebElement FinishPersonalizeThrivelybutton;
   @FindBy(xpath="//button[normalize-space(text())='Register For Free'][1]")
   WebElement Registerforfree; 
   @FindBy(xpath="//button[@class=\"btn-sec w100p mt10\"]")
   WebElement Register_Now;
   
   @FindBy(xpath="//button[normalize-space()='Continue']")
   WebElement Continue;
   
   @FindBy(xpath="//input[@placeholder='Set password']")
   WebElement setwebinarpassword;
    
   @FindBy(xpath="//button[normalize-space()='Complete Sign Up']")
   WebElement Completesignup;
   
   
   
   @FindBy(xpath="//div[@class=\"footer mt20\"]/following-sibling::p")
   WebElement skipandexplore_webinar;
   
   @FindBy(xpath="//a[normalize-space()='Select School']")
   WebElement Selectschoollink;
   
   
   
   @FindBy(xpath="//input[@placeholder='Confirm Email Address']")
   WebElement Confirmpassword;
   
   @FindBy(xpath="//button[normalize-space()='Complete Registration']")
   WebElement CompleteRegistration;
   
   
   @FindBy(xpath="//div[@class=\"wh100p bgfit bg-top ng-star-inserted\"][1]")
   WebElement Pastwebinar;
   
   @FindBy(xpath="//button[normalize-space()='Sign Up Here']")
   WebElement Signuphere;
   
   @FindBy(xpath="//button[normalize-space()='Login']")
	WebElement Loginbutton;
   
   
public void setLoginbutton() {
	   
	Loginbutton.click();
	   
   }
   
   
   
   
   
   
   public void setsignuphere() {
	   
	   Signuphere.click();
	   
   }
   
   public void setpastwebinar() {
	    
	   System.out.println("Element is: " + Pastwebinar);
	   waitForVisibility(Pastwebinar);
	   waitForClickability(Pastwebinar);
	   Pastwebinar.click();
		  	   
	   }
 
   
   public void setCompleteRegistartion() {
	    
	   CompleteRegistration.click();
		  	   
	   }
	  
   
   public void setConfirmEmailaddress(String Email)
   {
	   
	   Confirmpassword.sendKeys(Email);
		  	   
	   }
	  
   
   
public void setSelectschoollink() {
  	   
	Selectschoollink.click();
	  	   
   }
  
   
   
   public void skipandexplore_webinar() {
  	   
	   skipandexplore_webinar.click();
	  	   
   }
   
    
public void setcompletesignup() {
  	   
	Completesignup.click();
  	   
     }
   
   
   
   public void setwebinarpassword(String password) {
  	   
	   setwebinarpassword.sendKeys(password);
  	   
     }
   
   
   
   
 public void setcontinue() {
	 waitForVisibility(Continue);
	 Continue.click();
	   
   }
  
   
   public void setRegisterforfree() {
	   System.out.print("going to registerfor free");
	   waitForVisibility(Registerforfree);
	   waitForClickability(Registerforfree);
	   Registerforfree.click();
	   
   }
   
   
public void setRegisterNow() {
	   
	Register_Now.click();
	   
   }
   
   
   
   
   
   public void setEmailAddress(String email)
   {
	   
	  //
	   //EmailAddress.clear();
	   EmailAddress.sendKeys(email);
	  
   }
	public void setPassword(String pwd)
	{
		
		Password.sendKeys(pwd);
		
	}
	public void setFirstname(String firstname)
	
	{
		Firstname.sendKeys(firstname);
	}
	
	public void setLastname(String lastname)
	{
		Lastname.sendKeys(lastname);
	}
	
	public void setSelectgrade()
	
	{	
		Selectgrade.click();
				
	}
	
	public void setgradeoptions()
	
	{
		WebElement dropdown = driver.findElement(By.xpath("//select"));
	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dropdown);

	// then use Select to pick the option
	Select select = new Select(dropdown);
	select.selectByIndex(4);
	dropdown.click();

		//WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
		       // By.xpath("//select/option[5]")));
		//waitForVisibility(gradeoptions);
		//waitForClickability(gradeoptions);
		//gradeoptions.click();
		
	}
	
	public void setSignUpForfree()
	{
		
		SignUpForfree.click();
	}
	
	/*public void setUSSchool()
	//{
		USSchool.click();
		}
	*/
	
	public void setEnterSchoolName(String Schoolname)
	
	{
		waitForVisibility(EnterSchoolName);
		EnterSchoolName.sendKeys(Schoolname);
	}
	
	public void setSchoolSelect()
	
	{
		waitForClickability(SchoolSelect);
		SchoolSelect.click();
	}
	
	public void setDoneButton()
	{
		DoneButton.click();
	}
	
	public void setWelcomethrivelymodal()
	{
		NextButton.click();
	}
	
	public void setSelectRole()
	{
		selectrole.click();
	}
	
	public void setRoleOptions()
	{
		roleoptions.click();
	}
	
	public void  setSelectTeacherinterest()
	{
		teacherinterest.click();
	}
	
	public void setfinishPbutton()
	{
		FinishPersonalizeThrivelybutton.click();
	}
	
	
}