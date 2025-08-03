package sites.ecommerce.pageModels;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import sites.ecommerce.utilities.UtilityClassForPageModels;

public class CheckoutPage extends UtilityClassForPageModels{
	
	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="Input[placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(xpath="//span[text()=' India']")
	WebElement country;
	
	By countryLocator=By.xpath("//span[text()=' India']");
	
	@FindBy(css="div.actions a")
	WebElement placeOrder;
	
	@FindBy(css="h1.hero-primary")
	WebElement confirmationMessage;
	
	By confirmationMessageLocator=By.cssSelector("h1.hero-primary");
	
	public String proceedToSubmit() {
		selectCountry.sendKeys("India");
		waitForElementToAppear(countryLocator);
		country.click();
		placeOrder.click();
		
		waitForElementToAppear(confirmationMessageLocator);
		
		String actualText=confirmationMessage.getText();
		return actualText;
		
	}
}
