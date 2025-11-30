package practicesXpath;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeXpath3 {

	public static WebDriver driver;
	public static WebDriverWait wait ;
	
	public static void main(String[] args) {
		
		
		driver = new ChromeDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		driver.get("https://www.amazon.in");
		
		driver.manage().window().maximize();
		
		WebElement tab = driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li/descendant::a[text()='Mobiles']"));
		
		wait.until(ExpectedConditions.elementToBeClickable(tab)).click();
		
		By mobileOffer = By.xpath("(//div[contains(@class,'J5gfU')]/descendant::a/img)[position()<13]");
		
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(mobileOffer, 0));
		
		List<WebElement> l1 = new ArrayList<>();
		
		l1 = driver.findElements(mobileOffer);
		
		for(WebElement e : l1) {
			System.out.println(e.getDomAttribute("alt"));
		}
		
		
		
		
	
		
		
	}

}
