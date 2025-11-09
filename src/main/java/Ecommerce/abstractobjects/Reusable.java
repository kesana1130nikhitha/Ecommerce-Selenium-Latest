package Ecommerce.abstractobjects;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import eccommerce.pageobjects.Checkout;
import eccommerce.pageobjects.OrderPage;

public class Reusable {
	
	
	WebDriver Driver;
	public Reusable(WebDriver driver) {
		// only constructor can catch the driver
		this.Driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy( css="[routerlink*='cart']")
	 WebElement  cart ; 
	
	   @FindBy(css= "[routerlink='/dashboard/myorders']")
	    WebElement  Myorders;
	   
	 
	public  void gotTocartPage() {
		
		cart.click();
		
		//Checkout checkout = new Checkout(Driver);
		
	}
	public   OrderPage goTordersPage() {
		Myorders.click();
		OrderPage orderpage = new OrderPage(Driver);
		return orderpage;
		
	}

	public void waitforElementToAppear(By findBy)
	{	
	WebDriverWait wait = new WebDriverWait(Driver,10);
	wait.pollingEvery(Duration.ofMillis(300));
    wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    
	}
	
	public void waitforElementToDisapper(WebElement ele)
	{	
	WebDriverWait wait= new WebDriverWait(Driver,10);
	//wait.pollingEvery(Duration.ofMillis(300));
    wait.until(ExpectedConditions.invisibilityOf(ele));
    
	}
	
	
	public void waitforelementToBeClickable(By findby) {
		WebDriverWait wait = new WebDriverWait(Driver,10);
		wait.pollingEvery(Duration.ofMillis(300));
		wait.until(ExpectedConditions.elementToBeClickable(findby));
		
	}
	
	public void Scrolluntilelementvisible(WebElement element) {
		
		JavascriptExecutor js = ( JavascriptExecutor) Driver;
	    
		 js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);	
	}
	
	public void waitforelementToBeClickableforwebelemnet(WebElement element ) {
		
		WebDriverWait wait = new WebDriverWait(Driver, 5);
		wait.pollingEvery(Duration.ofMillis(300));
				
		wait.until(ExpectedConditions.elementToBeClickable(element));
		
	}
	

public boolean isElementPresent(By locator) {
    try {
        Driver.findElement(locator);
        return true;
    } catch (NoSuchElementException e) {
        return false;
    }
}


	
    	
	
}
