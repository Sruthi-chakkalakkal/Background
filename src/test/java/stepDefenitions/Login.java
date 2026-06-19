package stepDefenitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {
	
	WebDriver driver;
	
	
	@Given("User opens browser")
	public void user_opens_browser() {
	   driver= new ChromeDriver(); 
	}
	@Given("User navigates to login page")
	public void user_navigates_to_login_page() {
	    driver.get("https://www.saucedemo.com/");
	}
	@When("User enters valid username")
	public void user_enters_valid_username() {
	    driver.findElement(By.id("user-name")).sendKeys("standard_user");
	}
	@When("User enters valid password")
	public void user_enters_valid_password() {
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");

	}
	@When("User clicks login button")
	public void user_clicks_login_button() {
		 driver.findElement(By.id("login-button")).click();
	}
	@Then("Login should be successful")
	public void login_should_be_successful() {
	    System.out.println("Login success");
	}
	
	@Then("Logo should be displayed")
	public void logo_should_be_displayed() {
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]")).isDisplayed();
	}

}
