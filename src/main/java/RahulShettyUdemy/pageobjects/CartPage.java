package RahulShettyUdemy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyUdemy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(css=".totalRow button")
	WebElement cartCheckout;
	@FindBy(css=(".infoWrap h3"))
	List<WebElement> cartProducts;
	By loading=By.cssSelector(".ng-animating");

	

	public List<String> verifyCartProductNames()//(List<String> itemsToAdd)
	{
//		if(cartProducts.size()!= itemsToAdd.size()) 
//		{
//			return false;
//		}
//		for(String cartProd:itemsToAdd) 
//		{
//			boolean match= cartProducts.stream().anyMatch(prod-> prod.getText().equalsIgnoreCase(cartProd));
//			if(!match) 
//			{
//				return false;
//			}
//		}
//		return true;
		 waitForElementsToAppear(cartProducts);
		return cartProducts.stream()
				.map(prod-> prod.getText())
				.toList();
		

	} 
	public CheckOut letsCheckout() 
	{	//waitForelementToBeClickable(cartCheckout);
		//waitForElementToDisappear(loading);
		((JavascriptExecutor)driver).executeScript("arguments[0].click()", cartCheckout);
		//cartCheckout.click();
		CheckOut placeOrder= new CheckOut(driver);
		return placeOrder;
	}

}
