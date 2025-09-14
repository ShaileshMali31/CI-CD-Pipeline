package POM_New;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class POM_PF_Test_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		POM_PF pf = new POM_PF(driver);
		
		driver .get("https://www.saucedemo.com/v1/");
		
		
		pf.enterUserName("standard_user");
		pf.enterPassword("secret_sauce");
		pf.loginBtn.click();
	}
}
