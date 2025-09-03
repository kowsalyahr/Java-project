package test_cases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import page_objects.Classroom_Page;
import page_objects.Educator_Dashboard;
import test_base.Common_Class;
import test_base.Educator_helper_class;
import utilities.Dataproviders;
import utilities.ExtentManager;

@Listeners(utilities.ExtentManager.class)

public class TC_Educator_Signup extends Common_Class {

	String regexPattern = "https://qa\\.thrively\\.com/signin/invite/[\\w-]+/byEmail";
	String expectedSubject = "Invite from Khushi gowda at GECK";
	

	//@Test(priority=1)
    public void EducatorRegistrationTest() throws IOException {
        Classroom_Page classroom = new Classroom_Page(driver);
   
        classroom.setclickJoinButton();
        new Educator_helper_class(driver).Educator_Registartion(true); // true = clicked “Join” button
    }

	
	//@Test(priority=2)
    public void Educator_signup_via_invitemail() {
        try {
            String signupLink = getSignupLinkFromGmail(Email, password, expectedSubject, regexPattern);
            System.out.println("Signup Link: " + signupLink);
            driver.get(signupLink);

            new Educator_helper_class(driver).Educator_Registartion(false);// false = don’t click “Join” button

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to email link fetch error: " + e.getMessage());
        }
    }
  

	
    @Test(dataProvider = "webinarTypes", dataProviderClass = Dataproviders.class)
    public void Educator_signup_via_Webinar(String type) {
    	
        
        try {
        
            logger.info("webinar test case started");

            Educator_helper_class helper = new Educator_helper_class(driver);
            helper.EducatorSignUp_ViaWebinar(type);
          
            Educator_Dashboard Dashboard = new Educator_Dashboard(driver);
            Dashboard.setlogofflink();
           

        } catch (Exception e) {
            logger.info("Educator signup_via webinar test failed");
           
        }
    }

   
}
