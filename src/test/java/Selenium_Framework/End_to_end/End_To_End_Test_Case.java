package Selenium_Framework.End_to_end;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Framework.Pageobjects.Login_Page_Factory;

public class End_To_End_Test_Case {

	public static void main(String[] args) {
	
		//Setted up Global String for Product which we added in the cart
		String item = "IPHONE 13 PRO";
		
		WebDriver driver = new ChromeDriver();
		
		//Implicit Wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client");
		
		//Entering Username
		driver.findElement(By.id("userEmail")).sendKeys("Will@gmail.com");
		//Entering Password
		driver.findElement(By.id("userPassword")).sendKeys("123456789@Abc");
		//Clicking on Login Button
		driver.findElement(By.id("login")).click();
		
		Login_Page_Factory pf = new Login_Page_Factory(driver);
		//Grabbing all the elements into on varible called products with the help of common locator stored in List<WebElement>.
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		//Applying stream on products and from that removing one product each and getting text of it and checking whether it's equal or not which we added in cart.
		WebElement prod = products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(item)).findFirst().orElse(null);
		//Adding product into the cart.
		prod.findElement(By.cssSelector(".mb-3 button:last-of-type")).click();
		
		//Applying Explicit Wait on Particular Element.
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		//Waiting for particular element to make it visible.
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		//Waiting for particular element to make it disabled.
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		//Verifying the product which we want to add in cart added successfully or not.
		boolean result = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(item));
		//Validating with the help of AssertTrue.
	    Assert.assertTrue(result);
		
	    
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		Actions a = new Actions(driver);
		
		//Handling autosuggestive dropdown.
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "India").build().perform();
		//Waiting till the time that auto suggestive dropdown suggestion is visible.
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		//Clicking on dropdown suggestion which we want to select.
		driver.findElement(By.xpath("//button[@class='ta-item list-group-item ng-star-inserted'][2]")).click();
		//Clicking on Place Order Button.
		driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();
		//Grabbing the Order confirmation message.
		String confirmationMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		//Validating whether the message which grabbed and actual message are correct or not.
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order.")); 	
	}
}
