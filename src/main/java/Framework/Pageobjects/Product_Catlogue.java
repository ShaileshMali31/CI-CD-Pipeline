package Framework.Pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.Resuable_Components.Reusable_Components;

public class Product_Catlogue extends Reusable_Components {

		
	  WebDriver driver;
		
		public Product_Catlogue(WebDriver driver)
		{
		    super(driver);  // Super keyword sending driver from parent class to child class and this keyword we used to refer current class driver.
			this.driver = driver;
			PageFactory.initElements(driver, this); //Need to use this method to intialize webelments in the form of driver.findelement.
		}
		
//		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));   //This is the alternative way for below step. 
	   
		
		@FindBy(css = ".mb-3")
		List<WebElement> products;
		
		@FindBy(css = ".ng-animating")
		WebElement spinner;
		
	    By wait = By.cssSelector(".mb-3");
	    By addToCart = By.cssSelector(".card-body button:last-of-type");
	    By toastmsg = By.cssSelector("#toast-container");
		
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(wait);
		return products;
	}
	
	public WebElement getProductByName(String productName)
	{
        WebElement prod = getProductList().stream().filter(product->
        product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
        return prod;
	}

    public void addProductToCart(String productName)
    {
    	WebElement prod = getProductByName(productName);
    	prod.findElement(addToCart).click();
    	waitForElementToAppear(toastmsg);
    	waitForElementToDisappear(spinner);
    }

}
