package practicesXpath;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class XpathPractice4 {

	public static WebDriver driver;
	public static WebDriverWait wait;
	
	public static void main(String[] args) {
		
		try {
			driver = new ChromeDriver();
			wait = new WebDriverWait(driver, Duration.ofSeconds(3));
			driver.get("https://www.flipkart.com/");
			
			driver.manage().window().maximize();
			
			Actions action = new Actions(driver);
			
			WebElement electronics = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Electronics']")));
			
			action.moveToElement(electronics).perform();
			
			WebElement laptop_acc = driver.findElement(By.xpath("//div[@class='_16rZTH']/descendant::a[text()='Laptop Accessories']"));
			
			action.moveToElement(laptop_acc).perform();
			
			WebElement mouse = driver.findElement(By.xpath("//div[@class=\"uAl2uE\"]/following::a[text()='Mouse']"));
			
			action.moveToElement(mouse).click().build().perform();
			
			WebElement checkBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='checkbox']/following::div[text()='Special Price']")));
			
			checkBox.click();
			
			By mouseItems = By.xpath("(//div[contains(@class,'_75nlfW')]/descendant::div/following::a[@title])[position()<5]");
			
			wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(mouseItems,0));
			
			List<WebElement> l1 = new ArrayList<>();
			
			l1 = driver.findElements(mouseItems);
			
			for(WebElement i : l1) {
				System.out.println(i.getText());
			}
		}
		finally {
			
			driver.quit();
			System.out.println("Execution Completed");
		}
		

		
		
		

	}

}
