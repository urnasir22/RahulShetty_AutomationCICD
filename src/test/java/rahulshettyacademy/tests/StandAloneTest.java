package rahulshettyacademy.tests;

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

import rahulshettyacademy.pageObjects.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String productName = "ZARA COAT 3";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/");
		
		LandingPage landingPage = new LandingPage(driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("seleniumframework123@test.com");
		driver.findElement(By.id("userPassword")).sendKeys("Test@123");
		driver.findElement(By.id("login")).click();
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		//Fetch the list of all the WebElements of the product container
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		//First iterate over all the containers then then filter by text(before this go inside the container to find the element where 
		//text is available) then find first or else null
		WebElement prod = products.stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		
		//click on add to cart button of 'zara coat 3' product 
		prod.findElement(By.xpath(".//div[@class='card-body']/button[last()]")).click();
		
		//explicit wait for toast to appear
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		//explicit wait for animation to be disappear
		w.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		//explicit wait for Cart button to be clickable
		w.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']")));
		
		//click on cart button
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement cartBtn = driver.findElement(By.cssSelector("[routerlink*='cart']"));
		//cartBtn.click();
		js.executeScript("arguments[0].click();", cartBtn);
		
		//Verify that selected product is available in the cart or not
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		boolean productMatch = cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(productMatch);
		
		//click on Checkout button
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		//click on 'Select Country' text field
		driver.findElement(By.xpath("//*[@placeholder='Select Country']")).click();
		driver.findElement(By.xpath("//*[@placeholder='Select Country']")).sendKeys("ind");
		
		List<WebElement> options = driver.findElements(By.cssSelector(".ta-results button"));
		
		for(WebElement option: options) {
			if(option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
			}
		}
		
		//click on place order button
		driver.findElement(By.cssSelector(".actions a")).click();

	}

}

































