package test_cases;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import page_objects.Classroom_Page;
import page_objects.Educator_Registration_page;
import test_base.Common_Class;
@Listeners(utilities.ExtentManager.class)

public class TC_Login  extends Common_Class {

	
	
	@Test(dataProvider = "LoginData", dataProviderClass = utilities.Dataproviders.class)
	public void loginTest(String username, String password, String expectedResult){
		
		
		Classroom_Page classroom = new Classroom_Page(driver);
		classroom.setLoginLink();
		Educator_Registration_page registartion = new Educator_Registration_page(driver);
		registartion.setEmailAddress(username);
		registartion.setPassword(password);
		registartion.setLoginbutton();
      	
	}	

	
}



