package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class AmazonPageSD {
	
	public WebDriver driver;
	public WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
	
	@Before
	public void setUp() {
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("profile-directory=Default");
		
		 driver = new ChromeDriver(options) ;
		
		
	}
	

	@Given("User is on amazon home page")
	public void user_is_on_amazon_home_page() {
		
	   driver.get("https://www.amazon.in/");
	   driver.manage().window().maximize();
	   String title = driver.getTitle();
	   Assert.assertTrue(title.contains("Online"));
	    
	}
	@When("User click on location bar")
	public void user_click_on_location_bar() throws InterruptedException {
	   
		WebElement location = driver.findElement(By.xpath("//a[@id='nav-global-location-popover-link']"));
		location.click();
		
		Thread.sleep(3000);		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@id,'Zip')]")));
		
		WebElement pinCode = driver.findElement(By.xpath("//input[contains(@id,'Zip')]"));
		pinCode.sendKeys("12345");
		
		
		Thread.sleep(3000);	
		
		
		Thread.sleep(3000);	
	
		
	
	}

}
