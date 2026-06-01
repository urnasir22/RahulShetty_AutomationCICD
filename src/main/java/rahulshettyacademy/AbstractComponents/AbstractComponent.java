package rahulshettyacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageObjects.CartPage;
import rahulshettyacademy.pageObjects.OrderPage;

public class AbstractComponent {

	WebDriver driver;
	WebDriverWait w;

	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		w = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[routerlink*='cart']")
	WebElement cartBtn;
	
	@FindBy(css = "[routerlink*=myorders]")
	WebElement orderHeader;

	// explicit method for element to be visible by locator
	public void waitForElementToAppear(By findBy) {
		w.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	// explicit method for element to be visible by WebElement
		public void waitForWebElementToAppear(WebElement findBy) {
			w.until(ExpectedConditions.visibilityOf(findBy));
		}

	// explicit method for element to be disappear by WebElement
	public void waitForElementToDisappear(WebElement element) {
		w.until(ExpectedConditions.invisibilityOf(element));
	}

	// explicit method for element to be clickable by locator
	public void waitForElementToBeClickable(WebElement element) {
		w.until(ExpectedConditions.elementToBeClickable(element));
	}

	// click on cart button
	public CartPage clickOnCartBtn() {
		// click on cart button
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// cartBtn.click();
		js.executeScript("arguments[0].click();", cartBtn);
		
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public OrderPage clickOnOrdertBtn() {
		// click on order button
		orderHeader.click();
		
		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
	}

}


































