package eccommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Ecommerce.abstractobjects.Reusable;

public class login extends Reusable {
	
	WebDriver driver;
	
	public login(WebDriver Driver ) {
		super(Driver);
		this.driver = Driver;
		PageFactory.initElements(driver, this);
	}
	
	// there is no driver here , so in order to intialise this below elements - pagefactory .initelements 
    
    @FindBy(css="[id='userEmail']")
    WebElement username ;
    
    @FindBy(css="[id=userPassword]")
    WebElement userpassword;
    
     @FindBy(css="[name='login']")
     WebElement submit;
     
     @FindBy(css="[class*='flyInOut']")
     WebElement errormessage;
     
     By errorBY = By.cssSelector("[class*='flyInOut']");
     
     public Productpage loginApplication(String user, String password) {
    	 
    	 username.sendKeys(user);
    	 userpassword.sendKeys(password);
    	 submit.click();
    	 Productpage productcatalouge = new Productpage(driver);
		return productcatalouge ;
		  
     }
     
     public void Goto() {
    	 
    	 driver.get("https://rahulshettyacademy.com/client");
     }

	public  String getErrorMessage() {
		waitforElementToAppear(errorBY);
		String text = errormessage.getText();
		return text;
	
	}
     
     
     
     

}
