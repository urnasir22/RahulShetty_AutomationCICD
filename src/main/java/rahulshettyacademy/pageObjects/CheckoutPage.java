package rahulshettyacademy.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Select country placeholder field
	@FindBy(xpath = "//*[@placeholder='Select Country']")
	WebElement selectCountryField;

	// List of countries from suggestive dropdown
	@FindBy(css = ".ta-results button")
	List<WebElement> options;
	
	@FindBy(css=".actions a")
	WebElement placeOrderBtn;

	// Click on 'select county' field then type 'ind' then select 'India' from
	// suggestive dropdown
	public void selectCountry() {
		// click on 'Select Country' text field
		selectCountryField.click();

		// send ind
		selectCountryField.sendKeys("ind");

		// click on India
		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
			}
		}
	}
	
	public void clickPlaceOrderBtn() {
		placeOrderBtn.click();
	}

}































