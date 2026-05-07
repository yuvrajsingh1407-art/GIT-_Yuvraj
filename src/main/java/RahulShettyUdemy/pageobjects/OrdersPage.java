package RahulShettyUdemy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyUdemy.AbstractComponents.AbstractComponent;

public class OrdersPage extends AbstractComponent{
	WebDriver driver;
	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productName;  
	By findBy = By.cssSelector("tr td:nth-child(3)");
	
	public Boolean VerifyOrderDisplay(List<String> productList) 
	{	//waitForTextToBePresent(findBy);
		for(String product:productList) 
		{
			Boolean match= productName.stream().anyMatch(prod-> prod.getText().equalsIgnoreCase(product));
			if(!match) 
			{
				return false;
			}
		}
		return true;
		
	}
		
	}
