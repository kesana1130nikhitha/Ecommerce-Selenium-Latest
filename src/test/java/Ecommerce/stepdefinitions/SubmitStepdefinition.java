package Ecommerce.stepdefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Ecommerce.abstractobjects.Reusable;
import Ecommerce.practice.myproject.Basetest;
import eccommerce.pageobjects.Checkout;
import eccommerce.pageobjects.Productpage;
import eccommerce.pageobjects.login;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SubmitStepdefinition extends Basetest {
	
	public login landingpage ;
	public Productpage productcatlouge;
	
	@Given("I landed on the ecommerce page")
	public void i_landed_on_the_ecommerce_page() throws IOException {
		landingpage = launchingApplication();
	}
	
	@Given("^Handler login with (.+) and (.+)$")
	public void handler_login_with_kesana1130nikhitha_gmail_com_and_rahulshetty(String username, String password) {
		  productcatlouge =  landingpage.loginApplication(username,password);
		 
	}
	
	@When("^handler adds the item (.+) to the cart$")
	public void handler_adds_the_item_zara_coat_to_the_cart(String productname) {
	   
		 List<WebElement> Products = productcatlouge.getProductList();
		 productcatlouge.addtoCart(productname);
	}
	@And("naviagtes to the checkout page")
	public void naviagtes_to_the_checkout_page() {
		Reusable reusable = new Reusable(Driver);
	    reusable.gotTocartPage();  
	    Checkout checkout = new Checkout(Driver);
	    checkout.clickoncheckout();
	    checkout.checkoutpagetwo();
	}
	@Then("the message {string} got displayed")
	public void the_message_got_displayed(String expectedmessage) {
		  Checkout checkout = new Checkout(Driver);
		  String actualMessage =   checkout.confirmationmessage();
		 
		    Assert.assertEquals(actualMessage.trim(), expectedmessage.trim());
	   
	}
	
	@Then("^\"([^\"]* error message is displayed$")
	
	public void error_mssage_got_displayed(String actual) {
		 
		    String expected = landingpage.getErrorMessage();
		    Assert.assertEquals(actual.trim(),expected.trim());
			
	}
	
	

}
