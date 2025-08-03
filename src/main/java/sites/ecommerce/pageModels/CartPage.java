package sites.ecommerce.pageModels;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sites.ecommerce.utilities.UtilityClassForPageModels;

public class CartPage extends UtilityClassForPageModels{
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[contains(text(),'Checkout')]")
	WebElement checkoutButton;
	
	By cart=By.xpath("//div[@class='cart']");
	
	public CheckoutPage checkout() {
		waitForElementToAppear(cart);
		checkoutButton.click();
		
		return new CheckoutPage(driver);
		
	}
}
