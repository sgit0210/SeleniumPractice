package tests;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class SeleniumGrid {

		WebDriver driver;
		final static String url="http://192.168.29.157:4444/wd/hub";
		
		
		@Parameters("browser")
		@Test
		public void launchBrowser(String browser) throws MalformedURLException, InterruptedException {
			System.out.println("Browser name is: "+browser);
			URL gridURl = URI.create(url).toURL();
			
			if(browser.equalsIgnoreCase("chrome")) {
				ChromeOptions options = new ChromeOptions();
			//	URL gridUrl = new URL(url);
				
				driver = new RemoteWebDriver(gridURl, options);
			}
			
			else if(browser.equalsIgnoreCase("edge")) {
				EdgeOptions options = new EdgeOptions();
			//	URL gridUrl = new URL(url); //deprecated in jdk 21
				
				driver = new RemoteWebDriver(gridURl, options);
			}
	        else {
	            throw new IllegalArgumentException("Unsupported browser: " + browser);
	        }
			
			driver.get("https://www.google.com");
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
			wait.until(ExpectedConditions.titleContains("Google"));
			
			 System.out.println("Title on " + browser + ": " + driver.getTitle());
		        
		        driver.quit();
		}

}
