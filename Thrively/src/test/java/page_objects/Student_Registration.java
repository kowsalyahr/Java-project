

package page_objects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.epam.healenium.SelfHealingDriver;

public class Student_Registration extends Base_Class {
	 public Student_Registration(WebDriver driver) {
	        super(driver); // calls the Base_Class constructor
	    }

	@FindBy(xpath = "//button[normalize-space()='Join']")
	WebElement joinbutton;

	@FindBy(xpath = "//button[@id='ui-parent-account']")
	WebElement SignupwithEmail;

	@FindBy(xpath = "//select[@formcontrolname='month']")
	WebElement Monthdropdown;

	@FindBy(xpath = "//select[@formcontrolname='month']//option[@value='3']")
	WebElement Monthlist;

	@FindBy(xpath = "//select[@formcontrolname='day']")
	WebElement daydropdown;

	@FindBy(xpath = "//select[@formcontrolname='day']//option[@value='4']")
	WebElement dayslist;

	@FindBy(xpath = "//select[@formcontrolname='year']")
	WebElement yeardropdown;

	@FindBy(xpath = "//select[@formcontrolname='year']/option[4]")
	WebElement yearslist;

	@FindBy(xpath = "//input[@placeholder='Last Initial']")
	WebElement lastintialfiled;

	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement Usernamefiled;

	@FindBy(xpath = "//input[@placeholder='Retype Password']")
	WebElement Retypepassword;

	@FindBy(xpath = "//input[@placeholder='Enter Invite Code']")
	WebElement Studentinvitecode;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement submitbutton;

	@FindBy(xpath = "//button[normalize-space()='Confirm']")
	WebElement confirmbutton;

	@FindBy(xpath = "//button[normalize-space()='Next']")
	WebElement nextbutton;

	@FindBy(xpath = "//button[contains(@class,'thriveBtn') and contains(@class,'btn-sec') and contains(@class,'mt20') and contains(@class,'blk') and contains(@class,'mb20')]")
	WebElement Imfinished;

	@FindBy(xpath = "//input[@placeholder='Zip Code']")
	WebElement zipcode;

	@FindBy(xpath = "//button[normalize-space()='Get Started Today']")
	WebElement getstartedtoday;

	@FindBy(xpath = "(//div[@class='check-box-container eachIntArea ng-star-inserted'])[1]")
    WebElement firstInterest;
	

	@FindBy(xpath="//div[@class='gradientBotToTop'][1]")
	WebElement subinterest;
	    
	@FindBy(xpath="//h1[@class='f28 fw1']")
	WebElement LetsDiveDeeper;

	
	public void LetDiveDeeper()
	{	
		LetsDiveDeeper.click();
		
	}

	
	
	
	
	
	
	
	
	//List<WebElement> subinterests;

	//@FindBy(xpath = "//button[contains(@class,'thriveBtn') and contains(@class,'btn-sec') and contains(@class,'m15')]")
	//List<WebElement> continueinterest;

	@FindBy(xpath = "//div[@class='check-box-img w140 h120 bgfit']")
	List<WebElement> Aspirations;

	public void setimfinished() {
		Imfinished.click();
	}
	

	public void setnextbutton() {
		nextbutton.click();
	}

	/*public void setselectsubintrests() {
		for (WebElement subinterest : subinterests) {
			subinterest.click();
			for (WebElement continutbutton : continueinterest) {
				continutbutton.click();
			}
		}
	}*/

	public void setselselectaspiration() {
		int i = 0;
		for (WebElement Aspiration : Aspirations) {
			if (i < 3) {
				Aspiration.click();
				i++;
			}
		}
	}

	public void waitForInterestPage() {
      //  waitForVisibility(By.xpath("(//div[@class='check-box-container eachIntArea ng-star-inserted'])[1]"));
    }
	
	
	public void setSelectInterest() {
	    firstInterest.click();
	}
	
	
	public void waitForsubineterstClickable() {
	
		 
        subinterest.click();
    }
	
	
	public void setjoinbutton() {
		joinbutton.click();
	}

	public void setStudentSignUpEmail() {
		SignupwithEmail.click();
	}

	public void setMonthdropdown() {
		Monthdropdown.click();
	}

	public void setMonthdropdownoptions() {
		Monthlist.click();
	}

	public void setdaydropdown() {
		daydropdown.click();
	}

	public void setdaysdropdownoptions() {
		dayslist.click();
	}

	public void setyeardropdown() {
		yeardropdown.click();
	}

	public void setyeardropdownoptions() {
		yearslist.click();
	}

	public void setlastintialfiled(String lastintial) {
		lastintialfiled.sendKeys(lastintial);
	}

	public void setusernamefield(String username) {
		Usernamefiled.sendKeys(username);
	}

	public void setRetypepassword(String password) {
		Retypepassword.sendKeys(password);
	}

	public void setEnterivitecode() {
		Studentinvitecode.sendKeys("47QMSICM");
	}

	public void setsubmitbutton() {
		submitbutton.click();
	}

	public void setjoinclassconfirmation() {
		confirmbutton.click();
	}


	
}
