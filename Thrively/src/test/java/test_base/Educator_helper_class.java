package test_base;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import page_objects.Educator_Registration_page;

public class Educator_helper_class  extends Common_Class{

	
	WebDriver driver;

    public Educator_helper_class(WebDriver driver) {
        this.driver = driver;
    }
	
	
	public void Educator_Registartion(boolean fromJoinButton) {
        Educator_Registration_page registration = new Educator_Registration_page(driver);

        registration.setEmailAddress(StringGenerated() + "@gmail.com");
        logger.info("email entered");

        registration.setPassword(PasswordGenerated() + "Kow@");
        logger.info("password entered");

        if (fromJoinButton) {
            registration.setFirstname(StringGenerated());
            logger.info("first name entered");
        }

        registration.setLastname(StringGenerated());
        logger.info("lastname entered");

        registration.setSelectgrade();
        logger.info("select grade");

        registration.setgradeoptions();
        logger.info("select grade options");

        registration.setSignUpForfree();
        logger.info("clicked on sign up for free");

        registration.setEnterSchoolName("wes");
        logger.info("entered school name");

        registration.setSchoolSelect();
        logger.info("school selected");

        registration.setDoneButton();
        logger.info("clicked done");
    }
	
	
	public void EducatorSignUp_ViaWebinar(String type) {
	    try {
	        Educator_Registration_page registration = new Educator_Registration_page(driver);	

	        // 🔁 Step 1: Navigate first — only if 'past' webinar flow
	        if (type.equalsIgnoreCase("past")) {
	            registration.setpastwebinar();     // Opens the past webinar page
	            registration.setsignuphere();      // Navigates to sign-up form
	            logger.info("Navigated to sign-up page via past webinar");
	            registration = new Educator_Registration_page(driver);
	        }
 if(type.equalsIgnoreCase("new"))
{
	registration.setRegisterforfree();
}
	        // 🧾 Step 2: Generate test data
	        String email = StringGenerated() + "@gmail.com";
	        String password = StringGenerated() + "@121";

	        // 🧾 Step 3: Fill the form
	        registration.setEmailAddress(email);
	        logger.info("Email entered");

	        if (type.equalsIgnoreCase("past")) {
	            registration.setConfirmEmailaddress(email); // Only for past type
	        }

	        registration.setFirstname("kowsalya");
	        logger.info("First name entered");

	        registration.setLastname("gowda");
	        logger.info("Last name entered");

	        // ✅ Step 4: Register Now + Continue if 'new' webinar flow
	        if (type.equalsIgnoreCase("new")) {
	            registration.setRegisterNow();
	            registration.setcontinue();
	            logger.info("Clicked Register Now and Continue");
	        }

	       

	       if (type.equalsIgnoreCase("past")) {
	            registration.setPassword(password); // For past webinar, set it again
	        }
       if(type.equalsIgnoreCase("new"))
		 {
	 registration.setwebinarpassword(password);
     logger.info("Password entered");
     registration.setSelectgrade();
     registration.setgradeoptions();
     logger.info("Grade selected");
		 }
	       

	        // ✅ Step 6: School selection
	        if (type.equalsIgnoreCase("past")) {
	            registration.setSelectschoollink();        
	            registration.setEnterSchoolName("Wes"); 
	            registration.setSchoolSelect();	            
	            registration.setDoneButton(); 
	            registration.setgradeoptions();
	            logger.info("School selected for past webinar flow");
	        } else {
	            registration.setEnterSchoolName("Wes"); 
	            registration.setSchoolSelect();
	            logger.info("School selected for new webinar flow");
	        }

	        // ✅ Step 7: Complete registration
	        if (type.equalsIgnoreCase("past")) {
	            registration.setCompleteRegistartion();
	            logger.info("Clicked Complete Registration (past)");
	        } else {
	            registration.setcompletesignup();
	            logger.info("Clicked Complete Sign Up (new)");
	        }

	    } catch (Exception e) {
	        logger.error("Error during educator sign-up via webinar: " + e.getMessage());
	        e.printStackTrace();
	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }
	}

	

	
	
	
	
	
	
	
	
}
	
	
	
	

