package RahulShettyUdemy.pageobjects; 

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyUdemy.AbstractComponents.AbstractComponent;

public class ProductCatalouge extends AbstractComponent {
	WebDriver driver;
	
	public ProductCatalouge(WebDriver driver) 
	{
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	//page factory
	//finding products
	@FindBy(css=".mb-3")
	List<WebElement> products;
	@FindBy(css=".ng-animating")
	WebElement spinner;
	By productsBy=By.cssSelector(".mb-3");
	By loading=By.cssSelector(".ng-animating");
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	By toastContainer= By.id("toast-container");

	
	public List<WebElement> getProductList() 
	{	waitForElementToAppear(productsBy);
		return products;
	}
	public WebElement getProductByName(List<WebElement> prodList, String productsToAdd) throws InterruptedException 
	{
		WebElement prod = prodList.stream()
				.filter(product-> product.findElement(By.tagName("b")).getText().equals(productsToAdd))
				.findFirst()
				.orElse(null);
		return prod;
		
	}
	public void addProductTocart(List<String> productsToAdd) throws InterruptedException 
	{
		List<WebElement> currentProd = getProductList();
		for(String product:productsToAdd) 
		{
		WebElement prod= getProductByName(currentProd,product);
		WebElement btn = prod.findElement(addToCart);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
		waitForTextToBePresent(toastContainer);
		
	    Thread.sleep(2000);
		
		}
	}
	
	
	

}

