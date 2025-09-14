package Framework.Pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.Resuable_Components.Reusable_Components;

public class CheckoutPage extends Reusable_Components
{

	WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	  @FindBy(css ="[placeholder='Select Country']")
	  WebElement country;
	  
	  @FindBy(xpath = "/html/body/app-root/app-order/section/div/div/div[2]/div/div/div[3]/div[2]/div[2]/div/div[2]/a")
	  WebElement placeOrder;
	  
	  @FindBy(xpath = "//button[@class='ta-item list-group-item ng-star-inserted'][2]")
	  WebElement selectCountry;
	  
	  By result = By.cssSelector(".ta-results");
	  
	  public void selectCountry(String countryName)
	  {
		  Actions a = new Actions(driver);
			
			//Handling autosuggestive dropdown.
			a.sendKeys(country, countryName).build().perform();
			//Waiting till the time that auto suggestive dropdown suggestion is visible.
			waitForElementToAppear(result);
			//Clicking on dropdown suggestion which we want to select.
			selectCountry.click();
			//Clicking on Place Order Button.	
	  }
	  public Confirmationpage submitOrder()
	  {
			placeOrder.click();
			Confirmationpage page = new Confirmationpage(driver);
			return page;
	  }
	

}
