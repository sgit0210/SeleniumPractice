package practicesXpath;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeXPath2 {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js ;

	public static void main(String[] args) throws InterruptedException {
		
		try {
			driver = new ChromeDriver();
			wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			js = (JavascriptExecutor)driver;
			driver.get("https://www.flipkart.com/");
			Actions action = new Actions(driver);
			
			WebElement e1 = driver.findElement(By.cssSelector("[alt='Mobiles & Tablets']"));
			wait.until(ExpectedConditions.elementToBeClickable(e1)).click();
			
			WebElement e2 = driver.findElement(By.xpath("//div[text()='Operating System']"));
			wait.until(ExpectedConditions.elementToBeClickable(e2)).click();
			
			
			action.moveToElement(driver.findElement(By.xpath("//div[@title='Blackberry']"))).click().build().perform();
			
			
			By appleMob = By.xpath("//div[@id='container']/descendant::div[contains(@class,'row')]/descendant::div[contains(text(),'BlackBerry')]");
			
			wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(appleMob, 0));
			
			List<WebElement> l1 = driver.findElements(appleMob);
			
			//wait.until(ExpectedConditions.visibilityOfAllElements(l1));
			
			for(WebElement tag : l1) {
				System.out.println(tag.getText());
			}
			
			
			
			
		}
		
		
		finally {
			// TODO: handle finally clause
			driver.close();
			driver.quit();
		}

	}

}
