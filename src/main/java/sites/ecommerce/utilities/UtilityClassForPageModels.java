package sites.ecommerce.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UtilityClassForPageModels {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public UtilityClassForPageModels(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	
	public void waitForElementToAppear(By element) {
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(element));
	}
	
	public void waitForElementToDisappear(By element) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(element));
	}
	
	
}
