package eccommerce.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Ecommerce.abstractobjects.Reusable;

public class Checkout extends Reusable{

	WebDriver driver;

	public Checkout(WebDriver Driver) {
		super(Driver);
		this.driver=Driver; //assigning the passed driver to the class-level driver
		PageFactory.initElements(Driver, this);	
	}
	
	
 
     
	@FindBy(css=".totalRow button")
	WebElement checkout;	
	// WebElement checkout = Driver.findElement(By.cssSelector(".totalRow button"));
	
	@FindBy(css="*[@class =\"cartSection\"]/h3")
	List<WebElement> elements;
	
	@FindBy(css =".loader")
	
	WebElement loader;		
	
	//checkout page 2
	@FindBy(css=".form-group input")
	WebElement dropdown;
	
	   By dropdownsection =By.cssSelector(".ta-results");
	   
	   
	   
	   @FindBy(css="button.ng-star-inserted")
	      List<WebElement> dropdownOptions;
	   
	   
	   @FindBy(css=".action__submit")
	   WebElement submit;
	   
	   //Thank you page 
	 @FindBy(css="[class='hero-primary']")
	 WebElement message ;
	   
	   //checkoutpage 1
	   
	   public void clickoncheckout() {
		   
		   Scrolluntilelementvisible(checkout);
		   //waitforElementToDisapper(loader);
		   checkout.click();
	   }
	   
	   
	   
	   //checkpage2 actions
	       
	
	
	public void cartmatchedwithproductname(String productName) {
		
		elements.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
		
	}
	
		
	public void checkoutpagetwo() {
	    
         dropdown.sendKeys("IND");
         
         waitforElementToAppear(dropdownsection);

	      WebElement indiaOption = dropdownOptions.stream()
	          .filter(option -> option.getText().equals("India"))
	          .findFirst()
	          .orElseThrow(() -> new RuntimeException("India option not found"));
	      
	      Scrolluntilelementvisible(indiaOption);
	      waitforelementToBeClickableforwebelemnet(indiaOption);
	      clickusingjavascript(indiaOption);
	      Scrolluntilelementvisible(submit);
	      //waitforElementToDisapper(loader);
	      submit.click();
		
	}


	 public  void clickusingjavascript(WebElement Element) {
			
			JavascriptExecutor js = ( JavascriptExecutor) driver;
		      js.executeScript("arguments[0].click();", Element);

		}
	 
	 public String confirmationmessage() {
		String confirmationmessage = message.getText();
		 return confirmationmessage;
		 
	 }
	 
	 
	
	 
	  



	
	
	
	


	
	
	
	
	
	
	
}

