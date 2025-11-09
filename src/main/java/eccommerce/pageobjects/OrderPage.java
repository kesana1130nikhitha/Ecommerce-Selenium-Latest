package eccommerce.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ecommerce.abstractobjects.Reusable;

public class OrderPage extends Reusable{
	
	
	WebDriver driver;

	public OrderPage(WebDriver Driver) {
		super(Driver);
		this.driver=Driver; //assigning the passed driver to the class-level driver
		PageFactory.initElements(Driver, this);	
	}
	
	@FindBy(css=".totalRow button")
	WebElement checkout;	
	// WebElement checkout = Driver.findElement(By.cssSelector(".totalRow button"));
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> products;
	
	public  Boolean Verifyproductpagedisplay(String productname) {
		
		Boolean match = products.stream().anyMatch(product->product.
				getText().equalsIgnoreCase(productname));
		return match;
		
	}
	
	
	
	

}
