package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.epam.healenium.SelfHealingDriver;

public class Classroom_Page extends Base_Class {

	public Classroom_Page(WebDriver driver) {
        super(driver); // calls the Base_Class constructor
    }


    @FindBy(xpath = "//a[@data-testid=\"join-free\"]")
    WebElement joinForFree;

    @FindBy(css = "[datatest-id='sidemenu']")
    WebElement sideMenu;

    @FindBy(xpath = "//a[normalize-space()='Students']")
    WebElement studentsLink;

    @FindBy(xpath = "//a[normalize-space()='Parents']")
    WebElement parentLink;
    
    @FindBy(xpath="//a[normalize-space()='Login']")
	WebElement login;
    
    public void setLoginLink() {
    	login.click();
    	
    }

    public void setclickJoinButton() {
        joinForFree.click();
    }

    public void setclickHamburgerMenu() {
    	sideMenu.click();
    }

    public void setclickStudentLink() {
        studentsLink.click();
    }

    public void setclickParentLink() {
        parentLink.click();
    }
}
