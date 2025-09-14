package Framework.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.Resuable_Components.Reusable_Components;

public class Login_Page_Factory extends Reusable_Components{
		
	  WebDriver driver;
		
		public Login_Page_Factory(WebDriver driver)
		{
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
	//	WebElement userName = driver.findElement(By.id("userEmail"));
		
		@FindBy(id="userEmail")
		WebElement userName;	
		
		@FindBy(id="userPassword")
		WebElement password;
		
		@FindBy(id="login")
		WebElement submit;
		
		//Error validation locator
		@FindBy(css="[class*='flyInOut']")
		WebElement errorMsg;
			
		public Product_Catlogue loginApplication(String userId , String passkey)
		{
			userName.sendKeys(userId);
			password.sendKeys(passkey);
			submit.click();
			Product_Catlogue pc = new Product_Catlogue(driver);
			return pc;
		}	
		 //Errror validation method 
		public String getErrorMessage()
		{
		    //Error validation method created in Reusable_Components as well
			waitForWebElementToAppear(errorMsg);
			return errorMsg.getText();
		}
		public void getURL()
		{
		  driver.get("https://rahulshettyacademy.com/client");
		}
	}

