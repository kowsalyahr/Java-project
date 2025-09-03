package test_cases;

import java.time.Duration;

import org.testng.annotations.Test;

import test_base.Common_Class;
import page_objects.Classroom_Page;
import page_objects.Educator_Registration_page;
import page_objects.Student_Registration;



public class TC_Student_Signup extends Common_Class {
@Test
	public void Student_Registartion()
	{
	
		Classroom_Page Classroom = new Classroom_Page(driver);
		Educator_Registration_page EducatorRegistartion = new Educator_Registration_page(driver);
		Student_Registration Studentregistartion= new Student_Registration(driver);
		
		Classroom.setclickHamburgerMenu();
	Classroom.setclickStudentLink();
	Studentregistartion.setjoinbutton();
	Studentregistartion.setStudentSignUpEmail();
	Studentregistartion.setMonthdropdown();
	Studentregistartion.setMonthdropdownoptions();
	Studentregistartion.setdaysdropdownoptions();
		logger.info("day selected");
		Studentregistartion.setyeardropdown();
		Studentregistartion.setyeardropdownoptions();
		logger.info("year selected");
		EducatorRegistartion.setFirstname(StringGenerated());
	    logger.info("firstname entered");
	    Studentregistartion.setlastintialfiled("G");
	    logger.info("lastname entered");
	    Studentregistartion.setusernamefield(StringGenerated());
		logger.info("usernameentered");
		EducatorRegistartion.setPassword(PasswordGenerated());
		logger.info("password entered");
		Studentregistartion.setRetypepassword(Password);
		logger.info("retype passwprd entered is"+ Password);
		EducatorRegistartion.setSignUpForfree();	
		logger.info("clicked on the sign upf or free");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Studentregistartion.setEnterivitecode();
	    logger.info("invite code entered");
	    Studentregistartion.setsubmitbutton();
	    Studentregistartion.setjoinclassconfirmation();
		logger.info("invite code confirmed");
		Studentregistartion.waitForInterestPage();
		Studentregistartion.setSelectInterest();
		Studentregistartion.setnextbutton();
		logger.info("interest selected");
		Studentregistartion.LetDiveDeeper();
		Studentregistartion.waitForsubineterstClickable();		
		//Sreg.waitForSubinterest();
		//Sreg.setselectsubintrests();
		Studentregistartion.setnextbutton();
		Studentregistartion.setselselectaspiration();
		Studentregistartion.setimfinished();
		
		
	}
}
