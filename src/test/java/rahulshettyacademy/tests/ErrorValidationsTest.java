package rahulshettyacademy.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponent.BaseTest;
import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.CheckoutPage;
import rahulshettyacademy.pageObjects.LandingPage;
import rahulshettyacademy.pageObjects.ProductCataloguePage;

public class ErrorValidationsTest extends BaseTest{
	
	@Test
	public void  loginErrorValidation() throws IOException{
		// TODO Auto-generated method stub
		
		String useremail = "seleniumframework123@test.com";
		String password = "Test@123456";
		
		landingPage.loginApplication(useremail, password);
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		
	}
	
	@Test
	public void  ProductErrorValidation() throws IOException{
		// TODO Auto-generated method stub
		
		String productName = "ZARA COAT 3";
		String useremail = "seleniumframework123@test.com";
		String password = "Test@123";
		
		ProductCataloguePage productCataloguePage = landingPage.loginApplication(useremail, password);
		
		//click on add to cart button of 'zara coat 3' product 
		productCataloguePage.addProductToCart(productName);
		CartPage cartPage = productCataloguePage.clickOnCartBtn();
		
		//Verify that selected product is available in the cart or not
		boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
	
	}

}

































