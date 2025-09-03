package test_base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import com.epam.healenium.SelfHealingDriver;

import page_objects.Classroom_Page;
import page_objects.Parent_Dashboard;
import page_objects.Parent_Lander_page;
import page_objects.Parent_Registration_page;


public class Parent_Helper_class extends Common_Class{

	public void ParentSignupTest_Via_Inviteocde(WebDriver driver, String inviteCode) {
	    Classroom_Page classroom = new Classroom_Page(driver);
	    Parent_Registration_page registration = new Parent_Registration_page(driver);
	    Parent_Lander_page lander = new Parent_Lander_page(driver);
	    Parent_Dashboard dashboard = new Parent_Dashboard(driver);

        registration.setParentemail(StringGenerated() + "@Liftoffllc.com");
        registration.setcontinuebutton();
        registration.setFirstname(StringGenerated());
        registration.setlastname(StringGenerated());
        registration.setpassword("pass@121");
        registration.setCreateParentAccount();
	
        if (inviteCode != null && !inviteCode.isEmpty()) {
            dashboard.setEnterchildinvitecode(inviteCode);
            registration.setFirstname("Krunal");
            registration.setlastname("Pandya");
        } else {
            registration.setFirstname(StringGenerated());
            registration.setlastname(StringGenerated());
        }

        dashboard.setverifybutton();
        dashboard.setparentlogoff();
    }


    public void ParentSignupFlow(WebDriver driver, boolean isBuyAssessmentFlow) {
	        Classroom_Page classroom = new Classroom_Page(driver);
	        Parent_Registration_page registration = new Parent_Registration_page(driver);
	        Parent_Lander_page lander = new Parent_Lander_page(driver);
	        Parent_Dashboard dashboard = new Parent_Dashboard(driver);

	        classroom.setclickHamburgerMenu();
	        classroom.setclickParentLink();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        if (isBuyAssessmentFlow) {
	            lander.setLearnmore();
	            lander.setbuynowbutton();
	        } else {
	            lander.setsignuptoday();
	        }

	        registration.setParentemail(StringGenerated() + "@liftoffllc.com");
	        registration.setcontinuebutton();
	        registration.setFirstname(StringGenerated());
	        registration.setlastname(StringGenerated());
	        registration.setpassword(PasswordGenerated() + "Kow@");
	        registration.setCreateParentAccount();

	        if (isBuyAssessmentFlow) {
	        	registration.setnickname(StringGenerated());
	        	registration.setslect_agedropdown();
	        	registration.setselectage();
	        	registration.setgocheckout();
	        	registration.setEnterpormorcode("StrengthCode");
	        	registration.setPrmocodeapply();
	        	registration.setplaceorder();
	        	registration.setFirstname(StringGenerated());
	        	registration.setlastname(StringGenerated());
	        	registration.setchildusername(StringGenerated());
	        	registration.setpassword(PasswordGenerated());
	        	registration.setaddchild();
	        	dashboard.setparentlogoff();
	        }
    }
	        
	  public void ParentSignupTest_Via_Email() {
	    		Classroom_Page classroom = new Classroom_Page(driver);
	            Parent_Registration_page registration = new Parent_Registration_page(driver);
	            Parent_Lander_page lander = new Parent_Lander_page(driver);
	            Parent_Dashboard dashboard = new Parent_Dashboard(driver);
	            registration.setParentemail(StringGenerated() + "@Liftoffllc.com");
	            registration.setcontinuebutton();
	            registration.setFirstname(StringGenerated());
	            registration.setlastname(StringGenerated());
	            registration.setpassword("pass@121");
	            registration.setCreateParentAccount();
	            dashboard.setparentlogoff();
	        }
	          
	
	        

	    	      
	    }

	

	

