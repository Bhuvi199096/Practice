package StepPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.*;

public class StepsClass {

	public static WebDriver driver;


	@Given("Brower lauches in FB login page")
	public void loginPageDemo() {

		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}


	
	@When("I have entered username  {string} in the login page")
	public void i_have_entered_username_in_the_login_page(String uname) {
	   driver.findElement(By.id("user-name")).sendKeys(uname); 
	}

	@And("I have entered passwords  {string} in the login page")
	public void i_have_entered_passwords_in_the_login_page(String pass) {
	   
		driver.findElement(By.id("password")).sendKeys(pass);
		
	}

	
	@And("I have clicked login button")
	public void loginButtonDemo() {

		driver.findElement(By.id("login-button")).click();

	}

	@Then("Successfully logined")
	public void successDemo() {

		System.out.println("Successfully logined");	
	}


}


