package test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;
import test_base.Common_Class;
import test_base.Parent_Helper_class;
import utilities.Dataproviders;

public class TC_Parent_Signup extends Common_Class {

	String expectedSubject = "Rahul's teacher invited you to follow their progress on Thrively!";
	String regex = "https://qa\\.thrively\\.com/signin/invite/[\\w-]+/parentInvite";

	
	@Test(priority=1)
	public void parentsignup() {
	    new Parent_Helper_class().ParentSignupFlow(driver, false);
	}

	@Test(priority=2)
	public void parentsignupviabuyassessment() {
	    new Parent_Helper_class().ParentSignupFlow(driver, true);
	}

	
   @Test(priority=3, dataProvider = "inviteCodeOptions", dataProviderClass = Dataproviders.class)
   public void parentSignup_Via_InviteFlow(String inviteCode) {
   new Parent_Helper_class().ParentSignupTest_Via_Inviteocde(driver, inviteCode);
   }
   
	@Test(priority=4)
	public void parentSignupViaMail() {
	    try {	
	   	
          String signupLink = new Parent_Helper_class().getSignupLinkFromGmail(Email, Password, expectedSubject, regex);
	        System.out.println("Signup Link: " + signupLink);
	        driver.get(signupLink);

	        new Parent_Helper_class().ParentSignupTest_Via_Email();

	    } catch (Exception e) {
	        e.printStackTrace();
	        Assert.fail("Test failed due to email link fetch error: " + e.getMessage());
	    }
	}

}
 	

