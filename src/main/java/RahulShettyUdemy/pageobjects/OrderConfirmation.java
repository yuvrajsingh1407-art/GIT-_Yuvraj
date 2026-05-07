package RahulShettyUdemy.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyUdemy.AbstractComponents.AbstractComponent;

public class OrderConfirmation  extends AbstractComponent{
	WebDriver driver;
	public OrderConfirmation(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".hero-primary")
	WebElement confirmatiomText;
	
	public String getConfirmedMessage() {
		waitForElementToAppear(confirmatiomText);
		return confirmatiomText.getText();
		
	}

}
