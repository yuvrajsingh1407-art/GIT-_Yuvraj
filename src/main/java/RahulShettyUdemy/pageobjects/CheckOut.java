package RahulShettyUdemy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyUdemy.AbstractComponents.AbstractComponent;

public class CheckOut extends AbstractComponent {
	WebDriver driver;

	public CheckOut(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".btnn.action__submit")
	WebElement submit;
	@FindBy(css=".form-group .input.txt.text-validated")
	WebElement enterCountry;
	@FindBy(css="[class*='ta-item'] .ng-star-inserted")
	List<WebElement> suggestiveCountry;
	By countryDropdown = By.cssSelector("[class*='ta-item']");
	
	public void selectCountry(String countryName) 
	{	enterCountry.sendKeys(countryName);
		waitForElementToAppear(countryDropdown);
		suggestiveCountry.stream()
		.filter(country-> country.getText().equalsIgnoreCase(countryName))
		.findFirst()
		//.ifPresent(WebElement::click);
		.ifPresent(country -> {
            // Using JavaScript to click to avoid "ElementClickIntercepted"
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", country);
        });
	}
	public String SelectedCountry() {
		
		return enterCountry.getAttribute("value");
		
		
	}
	public OrderConfirmation cartCheckOut()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", submit);
		//submit.click();
		OrderConfirmation confirmOrder= new OrderConfirmation(driver);
		return confirmOrder;
	}	

}
