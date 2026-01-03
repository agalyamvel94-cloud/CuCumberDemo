package org.test;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class orangehrmLogin {
	
	WebDriver driver;
	
	@Given("User need to open the OrangeHRM url in Microsoft edge browser")
	public void user_need_to_open_the_orange_hrm_url_in_microsoft_edge_browser() {
	    driver = new ChromeDriver();
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@When("User need to enter username {string}")
	public void user_need_to_enter_username(String username) {
	   driver.findElement(By.name("username")).sendKeys(username);
	}                                                  
	@When("User need to enter password {string}")
	public void user_need_to_enter_password(String password) {
		driver.findElement(By.name("password")).sendKeys(password);
	}

	@When("user need to click the login button")
	public void user_need_to_click_the_login_button() throws Exception {
	 driver.findElement(By.xpath("//button[@type='submit']")).click();
	 Thread.sleep(2000);
	}

	@Then("user should endup with OrangeHRM dashboard page")
	public void user_should_endup_with_orange_hrm_dashboard_page() {
	    Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	}

	@Then("user should endup with OrangeHRM error page")
	public void user_should_endup_with_orange_hrm_error_page(io.cucumber.datatable.DataTable dataTable) {
	
		Assert.assertTrue(driver.getCurrentUrl().contains("login"));
	}



}
