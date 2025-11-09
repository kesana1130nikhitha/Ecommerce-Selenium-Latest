package Ecommerce.practice.myproject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import eccommerce.pageobjects.login;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Basetest {
	
	public WebDriver Driver;
	public login landingpage;
	
	public WebDriver intializedriver() throws IOException
	{
		//properties class 
	
		
		Properties prop = new Properties();
		
		FileInputStream File = new FileInputStream(System.getProperty("user.dir") +"\\src\\main\\java\\Globalvalue.properties");		
		prop.load(File);
		String browserName = System.getProperty("browserName")!= null ? System.getProperty("browserName"):prop.getProperty("browserName");
		System.out.println(browserName);
		
		
		
		
		if(browserName.contains("chrome"))
			
		{
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless")) {
			
			options.addArguments("headless");	   	
			
			}
	
			Driver = new ChromeDriver(options);
			Driver.manage().window().setSize(new Dimension(1920,1080));
			
		   
			
				    
		}
		else if(browserName.equalsIgnoreCase("Firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			Driver = new FirefoxDriver();
			
		}
		else if (browserName.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			Driver = new EdgeDriver();
		}
		
	    
	    Driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		   Driver.manage().window().maximize();
		   return Driver;
	   
	}
	
	
	public  List<HashMap<String,String>> getJsondatatoMap(String Filepath) throws IOException {
		//read json to String
		String stringdata = FileUtils.readFileToString((new File(Filepath)), StandardCharsets.UTF_8);
		 
		//read String to hashMap- jackson-data bind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(stringdata, new TypeReference
				<List<HashMap<String,String>>>()
		{});
		
		return data;
	}

	
	@BeforeMethod(alwaysRun = true)
	public login launchingApplication() throws IOException {
		
		Driver = intializedriver();
		
		   landingpage = new login(Driver);
		     landingpage.Goto();     
		     return landingpage;		     
	}
	@AfterMethod(alwaysRun = true)
	public void closingbrowser() {
		Driver.close();
	}
	
	
}
