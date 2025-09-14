package POM_New;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM_PF 
{
	WebDriver driver;
	
	POM_PF(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver , this);
	}

	  @FindBy (id = "user-name") WebElement userName;
	  
	  @FindBy (id = "password") WebElement pwd;
	  
	  @FindBy (id = "login-button") WebElement loginBtn;
	  
	  public void enterUserName(String uName)
	  {
		  userName.sendKeys(uName);
	  }
	  public void enterPassword(String Pass1)
	  {
		  pwd.sendKeys(Pass1);
	  }
	  public void loginUser()
	  {
		  loginBtn.click();
	  }
}
