package RahulShettyUdemy.SeleniumframeworkDesign;

import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Map<String, Object> prefs = new HashMap<String, Object>();
        
        // 2. Turn off the credential service and password manager
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
		ChromeOptions option = new ChromeOptions();
		option.setExperimentalOption("prefs", prefs);
		option.addArguments("--disable-notifications");
		option.addArguments("--disable-features=PasswordLeakDetection");
		option.addArguments("start-maximized");
		WebDriver driver= new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		String emailId="yuvrajsingh1407@gmail.com";
		String password="Stella@4126";
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys(emailId);
		driver.findElement(By.id("userPassword")).sendKeys(password);
		driver.findElement(By.id("login")).click();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		//Adding item in a list
		List<String> itemsToAdd= Arrays.asList("ZARA COAT 3", "ADIDAS ORIGINAL");
		for(String  item:itemsToAdd)
		{
		WebElement prod =products.stream()
				.filter(product->product.findElement(By.tagName("b"))
				.getText().equals(item))
				.findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("toast-container"), "Product Added To Cart"));
		String addToCart= driver.findElement(By.id("toast-container")).getText();                                                         //wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container"))).getText(); 
		//performance issue fixed
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		Assert.assertEquals("Product Added To Cart", addToCart);
		}
		//Adding in the cart
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".infoWrap h3"));
		for (String cprod:itemsToAdd) 
		{
			 boolean match = cartProducts.stream().anyMatch(prod-> prod.getText().equalsIgnoreCase(cprod));
			 Assert.assertTrue(match);
		}
		//checkout button click
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		//At Checkout Page
		driver.findElement(By.cssSelector(".form-group .input.txt.text-validated")).sendKeys("In");
		wait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.cssSelector("[class*='ta-item']"))));
	    List<WebElement> countryList = driver.findElements(By.cssSelector("[class*='ta-item'] .ng-star-inserted"));
	    countryList.stream()
	    .filter(country-> country.getText().equalsIgnoreCase("india"))
	    .findFirst()
	    .ifPresent(WebElement::click);
	    System.out.println(driver.findElement(By.cssSelector(".form-group .input.txt.text-validated")).getAttribute("value"));
	    
//		Actions a = new Actions(driver);
//		a.sendKeys(driver.findElement(By.cssSelector(".form-group .input.txt.text-validated")), "India").build().perform();
//		wait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.cssSelector("[class*='ta-item']"))));
//		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();;
	    
	    //Place Order
	    driver.findElement(By.cssSelector(".btnn.action__submit")).click();
	    String confirmation= driver.findElement(By.cssSelector(".hero-primary")).getText();
	    Assert.assertTrue(confirmation.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
