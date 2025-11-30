package practiceSeleniumCode;

import java.time.Duration;
import java.util.Set;

import org.apache.hc.core5.util.Asserts;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class DemoSelenium {
	
	public WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String expectedPrice="1,500";
		try {
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(6));
			driver.get("https://www.amazon.in");
			driver.manage().window().maximize();
			
			WebElement srchDrpDwn = driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
			
			
			srchDrpDwn.click();
			
			Select select = new Select(srchDrpDwn);
			
			select.selectByValue("search-alias=gift-cards");
			
			WebElement srchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
			
			srchBox.sendKeys("gift vouchers");
			
			srchBox.submit();
			
			WebElement occassion = driver.findElement(By.xpath("//a[contains(@aria-label,'Occasion')]"));
			 
			occassion.click();
			
			WebElement congCheckBox = driver.findElement(By.xpath("//span[text()='Congratulations']"));
			
			congCheckBox.click();
			
			WebElement product = driver.findElement(By.xpath("(//div/descendant::img[@alt='Amazon Pay Gift Card - Others (Digital)'])[1]"));
			
			product.click();
			wait.until(ExpectedConditions.numberOfWindowsToBe(2));
			
			String parentWindow = driver.getWindowHandle();
			
			Set<String> handles = driver.getWindowHandles();

			
			System.out.println("Window count: " + handles.size());
			
			for(String handle:handles) {
				if(!handle.equals(parentWindow)) {
					driver.switchTo().window(handle);
					wait.until(ExpectedConditions.titleContains("eGift Card"));
					String titleNextWindow = driver.getTitle();
					System.out.println(titleNextWindow);
				}

			}
			
			WebElement textBox = driver.findElement(By.xpath("//input[@id='gc-order-form-custom-amount']"));
			textBox.sendKeys("2500");
			
			
			wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='corePriceDisplay_desktop_feature_div']/descendant::span[text()='2,500']")));
			String actualPrice = driver.findElement(By.xpath("//div[@id='corePriceDisplay_desktop_feature_div']/descendant::span[text()='2,500']")).getText();
			
			Assert.assertEquals(actualPrice, expectedPrice,"Price not matched");
			
			

		}
		finally {
			if(driver!=null) {
				driver.quit();
			}
		}
		
		

	}

}
