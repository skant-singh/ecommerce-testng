package sites.ecommerce.testComponents;

import org.testng.Assert;
import org.testng.annotations.Test;

import sites.ecommerce.pageModels.CartPage;
import sites.ecommerce.pageModels.CheckoutPage;
import sites.ecommerce.pageModels.LandingPage;

public class BasicRegression extends BaseTest {
	
	@Test
	public void placeOrder() {
		
		LandingPage landingPage=loginPage.login("neeraj7366@gmail.com", "Neeraj@7366");
		CartPage cartPage=landingPage.selectProduct("ZARA COAT 3");
		CheckoutPage checkoutPage=cartPage.checkout();
		String orderConfirmationText=checkoutPage.proceedToSubmit();
		Assert.assertEquals(orderConfirmationText,"HANKYOU FOR THE ORDER.");
	}

}
