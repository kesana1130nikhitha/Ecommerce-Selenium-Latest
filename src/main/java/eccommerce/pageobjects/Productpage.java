package eccommerce.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Ecommerce.abstractobjects.Reusable;

public class Productpage extends Reusable{
	
	WebDriver driver;
	
	public Productpage(WebDriver Driver) {
		super(Driver);
		this.driver = Driver;
		PageFactory.initElements(driver, this);
	}
   
    @FindBy(css=".mb-3")
    List<WebElement> Products1;
    
    
    @FindBy(css=".ng-animating")
      WebElement  spinner ;  
    
 
    
   
    By ProductsBy = By.cssSelector(".mb-3");
    By  toastcontainer    = By.cssSelector("#toast-container");
    By  spinnerBy    = By.cssSelector(".ng-animating");
    
//dont create pagefactory for the search is within prod , tthis page factory will be helpful only when the search is within the driver 
    
//    @FindBy(css=".card-body button:last-of-type")
//     WebElement signinbutton;
    
    
    By addtoCart1 = By.cssSelector(".card-body button:last-of-type");
    public  List<WebElement> getProductList() {
    	
    	waitforElementToAppear(ProductsBy);
		return Products1;
    }            
    public WebElement getProductbyName(String productname) {
    	
    	 WebElement prod = getProductList().stream().filter(product->product.findElement(By.tagName("b")).getText().equals(productname)).findFirst().orElseThrow(); 
    	return prod;
    }
    
    public  void addtoCart(String productname) {
    
    	waitforelementToBeClickable(addtoCart1);
getProductbyName(productname).findElement(addtoCart1).click();

if (isElementPresent(toastcontainer)) {
    waitforElementToAppear(toastcontainer);
}

//if (isElementPresent(spinnerBy)) {
//	waitforElementToDisapper(spinner);
//}
	// waitforElementToAppear(toastcontainer);
	// waitforElementToDisapper(spinner);
      
	 
	 
	
    }
    
    
    
    

}
