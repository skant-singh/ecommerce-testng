package sites.ecommerce.pageModels;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import sites.ecommerce.utilities.UtilityClassForPageModels;

public class LoginPage extends UtilityClassForPageModels {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="input#userEmail")
	WebElement email;
	
	@FindBy(css="input#userPassword")
	WebElement password;
	
	@FindBy(css="input#login")
	WebElement loginButton;
	
	public LandingPage login(String mail,String userPassword) {
		email.sendKeys(mail);
		password.sendKeys(userPassword);
		loginButton.click();
		return new LandingPage(driver);
	}
}
