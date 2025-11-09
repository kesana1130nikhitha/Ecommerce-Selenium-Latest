package Ecommerce.practice.myproject;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.github.dockerjava.api.model.Driver;

import Ecommerce.abstractobjects.Reusable;
import eccommerce.pageobjects.Checkout;
import eccommerce.pageobjects.OrderPage;
import eccommerce.pageobjects.Productpage;
import eccommerce.pageobjects.login;


import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;



public class SubmitorderTest extends Basetest{
	
	 String productName = "ZARA COAT 3";
	@Test(dataProvider = "getdata" , groups = 
			{"purchase"})
	public void submitTest(HashMap<String,String>input) throws IOException
    {            	
   
    Productpage productcatlouge =  landingpage.loginApplication(input.get("email"),input.get("password"));
  
     List<WebElement> Products = productcatlouge.getProductList();
    		 System.out.println("product added");
    
	// productcatlouge.getProductbyName("ZARA-COAT 3");
    		 productcatlouge.addtoCart(input.get("product"));
    Reusable reusable = new Reusable(Driver);
    reusable.gotTocartPage();  
    Checkout checkout = new Checkout(Driver);
    checkout.clickoncheckout();
    checkout.checkoutpagetwo();
   
    }
	
	//To verify ARA COAT 3 is displaying in orders page 
	
	
	@Test(dependsOnMethods= {"submitTest"})
	public void OrderHistorytest() {
		
		//""
		 Productpage productcatlouge =  landingpage.loginApplication("kesana1130nikhitha@gmail.com", "Rahulshetty@11");
		 
		 OrderPage orderspage = productcatlouge.goTordersPage();
		  
		Assert.assertTrue(orderspage.Verifyproductpagedisplay(productName));
		
	}
	
	public void getScreenshot(String Testcasename) throws IOException {
		
		TakesScreenshot ts = (TakesScreenshot)Driver;
		 File source = ts.getScreenshotAs(OutputType.FILE);
		 File file = new File(System.getProperty("user.dir") + "//reports "+ Testcasename + ".png");
		  FileUtils.copyFile(source,file);
	}
	
	@DataProvider
	public  Object[][] getdata() throws IOException  {
		
		 List<HashMap<String, String>> data = getJsondatatoMap( System.getProperty
				 ("user.dir")+"\\src\\test\\java\\TestInputs\\data\\purchaseorder.json");
		 return new Object[][] {{data.get(0)},{data.get(1)}}; 
	}
	//Data parsing using 
	
//	HashMap<String,String> map = new HashMap<String,String>();
//	
//	map.put("email","Johnkesana@gmail.com");
//	map.put("password","Johnkesana@11");
//	map.put("product","ZARA COAT 3");
//	
//HashMap<String,String> map1 = new HashMap<String,String>();
//	
//	map1.put("email","kesana1130nikhitha@gmail.com");
//	map1.put("password","Rahulshetty@11");
//	map1.put("product","ADIDAS ORIGINAL");
//	return new Object[][] {{map},{map1}};
	
	
	//two dimensional array
	
//	public  Object[][] getdata() {
//		Object[][]  data =  { {"Johnkesana@gmail.com" ,"Johnkesana@11","ZARA COAT 3"}
//		,{"kesana1130nikhitha@gmail.com","Rahulshetty@11","ADIDAS ORIGINAL"},};
//		
//		return data;
//	}

	
	
	
}
