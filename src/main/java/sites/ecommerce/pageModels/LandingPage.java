package sites.ecommerce.pageModels;


import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sites.ecommerce.utilities.UtilityClassForPageModels;

public class LandingPage extends UtilityClassForPageModels {
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="div.container div.col-lg-4")
	List<WebElement> products;
	
	@FindBy(xpath="//ul//button[contains(text(),'Cart')]")
	WebElement cartButton;
	
	By alert=By.xpath("//div[@role='alert']");
	
	
	By container=By.cssSelector("div.container div.row");
	
	
	public CartPage selectProduct(String prod) {
		waitForElementToAppear(container);
		Stream<WebElement> s=products.stream().filter(p->prod.equalsIgnoreCase(p.findElement(By.tagName("b")).getText()));
		s.forEach(p->{
			p.findElement(By.xpath("//button[text()=' Add To Cart']")).click();
		});
		
		//waitForElementToAppear(alert);
		waitForElementToDisappear(alert);
		
		cartButton.click();
		
		return new CartPage(driver);
	}
	
	
	
	
}
