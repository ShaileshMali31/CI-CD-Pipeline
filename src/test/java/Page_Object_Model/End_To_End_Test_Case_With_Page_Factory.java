package Page_Object_Model;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Framework.BaseTestComponents.BaseTestComponents;
import Framework.Pageobjects.CartPage;
import Framework.Pageobjects.CheckoutPage;
import Framework.Pageobjects.Confirmationpage;
import Framework.Pageobjects.OrdersPage;
import Framework.Pageobjects.Product_Catlogue;

public class End_To_End_Test_Case_With_Page_Factory extends BaseTestComponents
{
   	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData" , groups = {"Purchase_with_Multiple_DataSets"})
	public void submitOrder(HashMap<String, String> input) throws IOException	
//	public void submitOrder(String userName, String password, String productName) throws IOException  // Using normal data provider 
	{
		//Setted up Global String for Product which we added in the cart
		
		Product_Catlogue pc = login.loginApplication(input.get("userName"), input.get("password")); // Way 2 Using HashMap
//		Product_Catlogue pc = login.loginApplication(userName, password);   // Way 1 Using normal DataProvider 2-D Array
		
		List<WebElement> products = pc.getProductList();
		pc.addProductToCart(productName); // Way 1 Using normal DataProvider 2-D Array
     	pc.addProductToCart(input.get("product"));  //Way 2 Using HashMap
		CartPage cp = pc.goToCartPage();
//		Boolean Match = cp.VerifyProductDisplay(productName);  // Way 1 Using normal DataProvider 2-D Array
		Boolean Match = cp.VerifyProductDisplay(input.get("product")); //Way 2 Using HashMap
	    Assert.assertTrue(Match);
	    CheckoutPage checkout = cp.goToCheckout();
        checkout.selectCountry("india");	
        Confirmationpage page = checkout.submitOrder();
        String finalProduct =  page.getConfirmationMessage();
        Assert.assertTrue(finalProduct.equalsIgnoreCase("Thankyou for the order."));
	}
	  //To verify Product is displaying in orders page or not.
	
	 @Test(dependsOnMethods = {"submitOrder"})
	 public void orderHistoryPage()
	 {
		 Product_Catlogue pc = login.loginApplication("Will@gmail.com", "123456789@Abc");
		 
		OrdersPage op =  pc.goToOrdersPage();
		Assert.assertTrue(op.VerifyOrderDisplay(productName)); 
	 }
	 
	 @DataProvider
	 public Object[][] getData() throws IOException
	 {
//		 HashMap<String,String> map = new HashMap<String,String>();
//		 map.put("userName", "Will@gmail.com");
//		 map.put("password", "123456789@Abc");
//		 map.put("product", "ZARA COAT 3");
//		 
//		 HashMap<String,String> map1 = new HashMap<String,String>();
//		 map1.put("userName", "Virat18@gmail.com");
//		 map1.put("password", "Virat@18");
//		 map1.put("product", "IPHONE 13 PRO");
		 
 		 List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\JsonData\\Data.json");
		 return new Object[][]  {{data.get(0)},{data.get(1)}}; //retrieving data in the index form.
//		 return new Object[][]  {{map},{map1}}; //Way 1 Using HashMap
//		 return new Object[][] {{"Will@gmail.com","123456789@Abc", "ZARA COAT 3"},{"Virat18@gmail.com", "Virat@18", "IPHONE 13 PRO"}}; //Way 2
		 
		//Above step using normal Data provider instead of HashMap method we commented above with same.
				 
	 }
}
