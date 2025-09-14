package POM_New;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class POM_Test_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		
		Page_Object_Model_New p1 = new Page_Object_Model_New(driver);
		
		
		driver.get("https://www.saucedemo.com/v1/");
		
		p1.enterUsername("standard_user");
		p1.enterPassword("secret_sauce");
		p1.loginUser();
		
		
		
		
	}

}
