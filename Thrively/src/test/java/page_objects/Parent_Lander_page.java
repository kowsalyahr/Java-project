package page_objects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.epam.healenium.SelfHealingDriver;

public class Parent_Lander_page extends Base_Class{
		
	public Parent_Lander_page(WebDriver driver) {
        super(driver); // calls the Base_Class constructor
    }
		
		
		@FindBy(id ="tId-parent-sign-up")
		WebElement SignUptoday;
		
		
		@FindBy(xpath="//a[@id=\"Tid-learn-more\"][1]")
		WebElement Lernmore;
	
		@FindBy(xpath="//a[normalize-space()='$24.99 - Buy it now']")
		WebElement buynowbutton;
		
		
		
		public void setsignuptoday()
		{
			
			SignUptoday.click();
			
		}
	
	
		public void setLearnmore()
		{
			 JavascriptExecutor js = (JavascriptExecutor) driver;
			 //js.executeScript("arguments[0].scrollIntoView(true);",Lernmore );
			 
			 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='Tid-learn-more'][1]")));
			 js.executeScript("window.scrollTo(0, 400)");
			 Lernmore.click();
			
		}
	
		public void setbuynowbutton()
		{
			
			buynowbutton.click();
			
			
		}
		
		
		
}
