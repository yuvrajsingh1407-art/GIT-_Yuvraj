package RahulShettyUdemy.AbstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import RahulShettyUdemy.pageobjects.CartPage;
import RahulShettyUdemy.pageobjects.OrdersPage;

public class AbstractComponent {
	WebDriver driver;
	WebDriverWait wait;
	public AbstractComponent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="[routerlink*='cart']")
	WebElement cart;
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderspage;
	By loading=By.cssSelector(".ng-animating");
	
	public void waitForElementToAppear(By findBy) {	
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForElementToAppear(WebElement we) {	
		wait.until(ExpectedConditions.visibilityOf(we));
	}
	public void waitForElementToDisappear(By findBy) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}
	public void waitForTextToBePresent(By findBy) {
		wait.until(ExpectedConditions.textToBePresentInElementLocated(findBy,"Product Added To Cart"));
	}
	public void waitForelementToBeClickable(WebElement cart) 
	{
		wait.until(ExpectedConditions.elementToBeClickable(cart));
		
	}
	public void waitToPresenceOfElement(By findBy) 
	{
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(findBy));
	}
	public void waitForElementsToAppear(List<WebElement> findBy) {	
		wait.until(ExpectedConditions.visibilityOfAllElements(findBy));
	}
	public CartPage goToCartPage() 
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", cart);
	    
	    // Then wait for it to be clickable
	    waitForelementToBeClickable(cart);
	    waitForElementToDisappear(loading);
	    js.executeScript("arguments[0].click()", cart);
		
		//waitForelementToBeClickable(cart);
		//cart.click();
		CartPage cartCheckout= new CartPage(driver);
		return cartCheckout;
	}
	public OrdersPage goToOrdersPage() 
	{
		waitForElementToDisappear(loading);
		waitForelementToBeClickable(orderspage);
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", orderspage);
		OrdersPage orders= new OrdersPage(driver);
		return orders;
	}
	
	
	

}
