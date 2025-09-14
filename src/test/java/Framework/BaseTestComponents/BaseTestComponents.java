package Framework.BaseTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Framework.Pageobjects.Login_Page_Factory;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTestComponents 
{
	public WebDriver driver;
	public Login_Page_Factory login;
	
	public WebDriver intializeDriver() throws FileNotFoundException
	{
		//Properties class is used to load the .property files
		Properties prop = new Properties();       
		//System.getPropety(user.dir) will hide the project path.
		//Properties class will ask input file in InputStream format that's why we are converting that file into input stream file format.
		FileInputStream fis = new FileInputStream("C:\\Users\\shail\\eclipse-workspace\\New\\Java\\Framework\\src\\main\\java\\Framework\\Resources\\GlobalData.properties"); 
		try {
			prop.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String browserName = System.getProperty("browser")!=null? System.getProperty("browser") :prop.getProperty("browser");
		//Using browser as per out need whichever we want to open.
//		String browserName = prop.getProperty("browser");
		
	    if(browserName.contains("chrome"))
	    {
	    	ChromeOptions options = new ChromeOptions();
	         if(browserName.contains("headless"))
	         {
	         options.addArguments("headless");
	    }
	     driver = new ChromeDriver(options);
	     driver.manage().window().setSize(new Dimension(1440,900));
	    }
	    else if(browserName.equalsIgnoreCase("edge"))
	    {
	         driver = new EdgeDriver();
	    }
	    else if(browserName.equalsIgnoreCase("firefox"))
	    {
	    	System.setProperty("webdriver.gecko.driver", "geckodriver stored path");
	         driver = new FirefoxDriver();
	    }
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	
	
	//JsonData Reader Code
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//Below step will read Json data to string with the help of one java utility i.e. FileUtils.
		String jsonContent = FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
	  
	//String to HashMap - We need to add JacksonBind dependency in our project so it can convert String file into HashMap.
		
		ObjectMapper mapper = new ObjectMapper();
		
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){
		});
		return data;
	}
	
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		//Casting driver to tell like we need to capture screenshot with the help of TakesScreenshot class
		TakesScreenshot ts = (TakesScreenshot)driver;
		//Here with the help of OutputType we are telling like in which format we need to create file. eg.File
		File source = ts.getScreenshotAs(OutputType.FILE);
		//Here des path we need to give in file formt that's why we are using file class and giving path in fileclass as arg.
		File file = new File(System.getProperty("C:\\Users\\shail\\eclipse-workspace\\New\\Java\\Framework") + "//reports//" + testCaseName + ".png");
		//Copying file from source to destination
		FileUtils.copyFile(source, file);
		//testCaseName par will grab the failed test case name.	  
		return System.getProperty("C:\\Users\\shail\\eclipse-workspace\\New\\Java\\Framework") + "//reports//" + testCaseName + ".png";
	}
	
	@BeforeMethod(alwaysRun = true)  //This method is not included in groups but Error_Handling group is dependent on it so to as this is 
	//BeforeMethod we need to make it (alwaysRun = true) so it will pick it for all required groups not only for particular group or test.
	
	public Login_Page_Factory launchApplication() throws IOException
	{
		//Bcz of browser setup we called this above method
	    intializeDriver();
	    //These below two line will be required everytime to login and open url that's why we kept it.
	    login = new Login_Page_Factory(driver);
		login.getURL(); 
		//To access required methods we are returning below object.
		return login;
	}
	@AfterMethod(alwaysRun = true)
	public void tearDown()
	{
		driver.close();
	}
}
