package POM_New;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Page_Object_Model_New
{
	
	WebDriver driver;
	
	Page_Object_Model_New(WebDriver driver)
	{
		this.driver = driver;
	}	
	By userName = By.id("user-name");
	By passWord = By.id("password");
	By login = By.id("login-button");
	
	public void enterUsername(String UserId)
	{
		driver.findElement(userName).sendKeys(UserId);;
	}
	public void enterPassword(String pwd)
	{
		driver.findElement(passWord).sendKeys(pwd); 
	}
	public void loginUser()
	{
		driver.findElement(login).click();
	}
}
