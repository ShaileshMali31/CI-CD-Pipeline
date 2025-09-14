package Page_Object_Model;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import Framework.BaseTestComponents.BaseTestComponents;
import Framework.Pageobjects.CartPage;
import Framework.Pageobjects.Product_Catlogue;

public class Error_Validation extends BaseTestComponents
{

	@Test(groups = {"Error-Handling"},retryAnalyzer = Framework.BaseTestComponents.Retry.class)
	public void loginErrorValidation() throws IOException
	{
	    String productName = "ZARA COAT 3";
	    login.loginApplication("Will@gmail.com", "0123456789@Abc");
	    Assert.assertEquals("Incorrect email and password.", login.getErrorMessage());			
	}
// With the help of error validation message we are validating if login fail texts are matching or not.

   @Test()
   public void productErrorValidation()
   {
	   String productName = "ZARA COAT 3";
		
		
		
		Product_Catlogue pc = login.loginApplication("Will@gmail.com", "123456789@Abc");
		
		List<WebElement> products = pc.getProductList();
		pc.addProductToCart(productName);
		CartPage cp = pc.goToCartPage();
		Boolean Match = cp.VerifyProductDisplay("ZARA COAT 33");
	    Assert.assertFalse(Match);
   }
   }