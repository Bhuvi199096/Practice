package StepPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BaseClass;
import io.cucumber.java.en.*;

public class OrangeStep extends BaseClass{

	public static WebDriver driver;
	private WebElement element;
	
	@Given("User is on Ornage HRM page")
	public void user_is_on_ornage_hrm_page() {
	 browserLaunch("Edge", "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	@When("User enters the Username on Login page")
	public void user_enters_the_username_on_login_page() {
		
		
		WebElement user = driver.findElement(By.name("username"));
		user.sendKeys("Admin");
	   
	}
	@When("User enters the Password on Login page")
	public void user_enters_the_password_on_login_page() {
	    
		driver.findElement(By.name("password")).sendKeys("admin123");
	}
	@When("User clicks on Login Button in Login page")
	public void user_clicks_on_login_button_in_login_page() {
	    
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}
	@Then("User should see the Home Page")
	public void user_should_see_the_home_page() {
	 System.out.println("Login Success"); 
		
	}

}
