package Ecommerce.practice.myproject;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Practice2 {
	
	public static void main( String[] args )
    {
        
    	WebDriverManager.chromedriver().setup();
    	
    WebDriver Driver = new ChromeDriver();
    Driver.manage().window().maximize();
    String productName = "ZARA COAT 3";
    Driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
   
    Driver.get("https://rahulshettyacademy.com/client");
    //login page
    Driver.findElement(By.cssSelector("[id='userEmail']")).sendKeys("kesana1130nikhitha@gmail.com");
  Driver.findElement(By.cssSelector("[id=userPassword]")).sendKeys("Rahulshetty@11");
   Driver.findElement(By.cssSelector("[name='login']")).click();
    
    
      List<WebElement> Products = Driver.findElements(By.cssSelector(".mb-3"));
     
      WebElement prod = Products.stream().filter(product->product.findElement(By.tagName("b")).getText().equals(productName)).findFirst().orElseThrow();
      
      WebDriverWait wait1 = new WebDriverWait(Driver,5);
      wait1.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".card-body button:last-of-type")));
      prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
      
      WebDriverWait wait =  new WebDriverWait(Driver,10);
      
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
      wait.until(ExpectedConditions.invisibilityOf(Driver.findElement(By.cssSelector(".ng-animating"))));
      Driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
      
      ////
      
      
      List<WebElement> elements =  Driver.findElements(By.xpath("*[@class =\"cartSection\"]/h3"));
      
      elements.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
     
     // js.executeScript(, args);
      //checkout page 
      
      WebElement checkout = Driver.findElement(By.cssSelector(".totalRow button"));
      
      JavascriptExecutor js = ( JavascriptExecutor) Driver;
     js.executeScript("arguments[0].scrollIntoView(true)",checkout);
      //js.executeScript("arguments[0].scrollIntoView({block: 'center'});", checkout);
      wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loader"))); // Replace with actual selector
     //wait.until(ExpectedConditions.elementToBeClickable(checkout));
      checkout.click();
      
      
      
   // Type "IND" to trigger the dropdown
      Driver.findElement(By.cssSelector(".form-group input")).sendKeys("IND");

      // Wait for dropdown results to appear
      
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

      // Get all dropdown options
      List<WebElement> dropdownOptions = Driver.findElements(By.cssSelector("button.ng-star-inserted"));

      // Find the "India" option
      WebElement indiaOption = dropdownOptions.stream()
          .filter(option -> option.getText().equals("India"))
          .findFirst()
          .orElseThrow(() -> new RuntimeException("India option not found"));

      // Scroll to the element using centered view
     
      js.executeScript("arguments[0].scrollIntoView({block: 'center'});", indiaOption);

      // Wait until it's clickable
      wait.until(ExpectedConditions.elementToBeClickable(indiaOption));

      // Click using JavaScript to avoid interception
      js.executeScript("arguments[0].click();", indiaOption);

      
      
      
//  Driver.findElement(By.cssSelector(".form-group input")).sendKeys("IND");
//    
//       List<WebElement> Dropdownoptions = Driver.findElements(By.cssSelector("button.ng-star-inserted"));
//    //  js.executeScript("arguments[0].scrollIntoView(true)",Dropdownoptions);
//       
//WebElement indiaoption = Dropdownoptions.stream().filter(option->option.getText().equals("India")).findFirst().orElseThrow();
//
//js.executeScript("arguments[0].scrollIntoView(true)",indiaoption);
//
//wait.until(ExpectedConditions.visibilityOfAllElements(Dropdownoptions));   		  
//		indiaoption.click();
      
//      Actions a = new Actions(Driver);
//      a.sendKeys(Driver.findElement
//    		  (By.cssSelector("[placeholder='Select Country']")), "India").build().perform();
//     
//    WebElement indiaoption = Driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]"));
//    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
    //  js.executeScript("arguments[0].scrollIntoView(true)",indiaoption);
    
//    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", indiaoption);
//    wait.until(ExpectedConditions.elementToBeClickable(indiaoption));
//   indiaoption.click();
      
           
			
  WebElement placeorder = Driver.findElement(By.cssSelector(".action__submit"));
  js.executeScript("arguments[0].scrollIntoView(true)",placeorder);
  wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loader"))); // Replace with actual selector
 // wait.until(ExpectedConditions.visibilityOf(placeorder));
  placeorder.click();
  
    }

	
}
