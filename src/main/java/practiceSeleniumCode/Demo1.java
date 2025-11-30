package practiceSeleniumCode;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo1 {
	public static WebDriver driver;
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		try {
			driver = new ChromeDriver();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			
			driver.get("https://www.orangehrm.com/");
			
			wait.until(ExpectedConditions.titleContains("HRMS"));
			
			Thread.sleep(2000);
			
//			Alert alert = driver.switchTo().alert();
//			
//			alert.dismiss();
			
			WebElement deny = driver.findElement(By.xpath("//button[@id='CybotCookiebotDialogBodyButtonDecline']"));
			
			deny.click();
			
			By training = By.xpath("//h3[text()='Culture']/parent::div/"
							+ "following::div[contains(@class,'product-list')]/descendant::li[text()='Training']");
			
			WebElement train= wait.until(ExpectedConditions.visibilityOfElementLocated(training));
			
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", train);
			
			wait.until(ExpectedConditions.elementToBeClickable(train));
			
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", train);
			
			WebElement e = driver.findElement(By.xpath("(//div[contains(@class,'item-title')]/h5)[3]"));
			
			wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("(//div[contains(@class,'item-title')]/h5)[3]")));
			
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", e);
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", e);
			
			//e.click();
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//h3[text()='Course Completion Reminders']/ancestor::div/descendant::li)[3]")));
			
			String note = driver.findElement(By.xpath("(//h3[text()='Course Completion Reminders']/ancestor::div/descendant::li)[3]")).getText();
			
			System.out.println(note);
			
		}
		
		finally {
			if(driver!=null) {
				driver.quit();
			}
		}
		

	}

}
