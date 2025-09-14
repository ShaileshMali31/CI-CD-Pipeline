package Framework.Resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG 
{
	public static ExtentReports getReportObject()
	{
		String path = System.getProperty("C:\\Users\\shail\\eclipse-workspace\\New\\Java\\Framework")+"//reports//index.html";  //Path where we are creating the extent report and storing in one variable.
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);   //All the configuration will be doing in the ESP class and path we are giving here as an arg.
		reporter.config().setReportName("Web Automation Results"); //Setting up the Report Name
		reporter.config().setDocumentTitle("Test Results"); // Setting up the Document Title/ Tab Title
		
		ExtentReports extent = new ExtentReports();  //Main Class which is responsible for creating the Extent Report and also we are attaching above ESP report here in below step using attachreporter method.
		extent.attachReporter(reporter); //Attching ESP report here using above var.
		extent.setSystemInfo("Test Engineer", "Shailesh Mali");	//Setting System Info.
		return extent;
	}

}
