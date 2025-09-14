package Framework.Pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.Resuable_Components.Reusable_Components;

public class Confirmationpage extends Reusable_Components
{
	public Confirmationpage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}		
		@FindBy(css = ".hero-primary")
		WebElement confirmationMessage;			
		public String getConfirmationMessage()
		{
			return confirmationMessage.getText();
		}
}
