package Ecommerce.practice.myproject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Errorvalidationstest extends Basetest {
	
	
	@Test(groups= {"ErrorHandling"})
	public void loginError() {
		String productName = "ZARA COAT 3";
	    landingpage.loginApplication("kesana1130nikhitha@gmail.com", "Rahlshetty@11");
	    String actual = "Incorrect email or password.";
	    String expected = landingpage.getErrorMessage();
	    Assert.assertEquals(actual.trim(),expected.trim());
		
	}
	
	
}
