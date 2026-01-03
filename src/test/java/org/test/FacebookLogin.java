package org.test;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class FacebookLogin {
	WebDriver driver;
	@Given("User need to open the chrome browser")
	public void browserSetup() {
	    driver = new ChromeDriver(); 
	    driver.get("https://www.facebook.com/");
	}

	@When("user enters invalid username")
	public void user_enters_invalid_username() {
	    driver.findElement(By.id("email")).sendKeys("agalya");
	}

	@When("user enters invalid password")
	public void user_enters_invalid_password() {
	    driver.findElement(By.id("pass")).sendKeys("agal123");	}

	@When("user clicks the login button")
	public void user_clicks_the_login_button() {
	driver.findElement(By.name("login")).click();    
	}

	@Then("user should go to error page")
	public void user_should_go_to_error_page() {
//		String actualErrorMessage = driver.findElement(
//                By.xpath("//div[contains(text(),'The email address or mobile number you entered isn't connected to an account. ')]")
//        ).getText();
//
//        // Expected error message (partial match)
//        String expectedErrorMessage = "The email address or mobile number you entered isn't connected to an account. ";
//
//        // Assertion
//        Assert.assertTrue(
//                actualErrorMessage.contains(expectedErrorMessage));
        
        Assert.assertTrue(driver.getCurrentUrl().contains("authentication"));
	}


}
