package step_Definations;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import Framework.BaseTestComponents.BaseTestComponents;
import Framework.Pageobjects.CartPage;
import Framework.Pageobjects.CheckoutPage;
import Framework.Pageobjects.Confirmationpage;
import Framework.Pageobjects.Login_Page_Factory;
import Framework.Pageobjects.Product_Catlogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinationImplementation extends BaseTestComponents
{
	public Login_Page_Factory login;
	public Product_Catlogue pc;
	public Confirmationpage page;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		login = launchApplication();
	}
	
	@Given ("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String userName, String password)
	{
		 pc = login.loginApplication(userName, password);
	}
	
	@When ("^I add product (.+) to Cart$") 
	public void I_add_product_to_Cart(String productName)
	{
		List<WebElement> products = pc.getProductList();
		pc.addProductToCart(productName); 
	}
	@When("^Checkout (.+) and submit the order$")
	public void Checkout_submit_the_order(String productName)
	{
		CartPage cp = pc.goToCartPage();
//		Boolean Match = cp.VerifyProductDisplay(productName);  // Way 1 Using normal DataProvider 2-D Array
		Boolean Match = cp.VerifyProductDisplay(productName); //Way 2 Using HashMap
	    Assert.assertTrue(Match);
	    CheckoutPage checkout = cp.goToCheckout();
        checkout.selectCountry("india");	
        page = checkout.submitOrder();
	}
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_on_ConfirmationPage(String string)
	{
		 String finalProduct =  page.getConfirmationMessage();
	     Assert.assertTrue(finalProduct.equalsIgnoreCase(string));
	}
	@Then("{string} message is displayed")
	public void something_message_is_displayed(String string1)
	{
		  Assert.assertEquals(string1, login.getErrorMessage());	
		  driver.close();
	}
}
