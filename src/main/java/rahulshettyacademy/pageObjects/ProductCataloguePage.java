package rahulshettyacademy.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class ProductCataloguePage extends AbstractComponent {

	WebDriver driver;

	public ProductCataloguePage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;

	@FindBy(css = ".ng-animating")
	WebElement animation;

	@FindBy(css = "[routerlink*='cart']")
	WebElement cartBtn;

	By productsList = By.cssSelector(".mb-3");
	By addToCart = By.xpath(".//div[@class='card-body']/button[last()]");
	By toast = By.cssSelector("#toast-container");

	public List<WebElement> getProductList() {
		waitForElementToAppear(productsList);
		return products;
	}

	public WebElement getProductByName(String productName) {
		// First iterate over all the containers then then filter by text(before this go
		// inside the container to find the element where
		// text is available) then find first or else null
		WebElement prod = getProductList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;
	}

	// click on add to cart button of 'zara coat 3' product
	public void addProductToCart(String productName) {

		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();

		// explicit wait for toast to appear
		waitForElementToAppear(toast);
		// explicit wait for animation to be disappear
		waitForElementToDisappear(animation);
		// explicit method for cart button element to be clickable by Element
		waitForElementToBeClickable(cartBtn);

	}


}


































