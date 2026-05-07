package RahulShettyUdemy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyUdemy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	
	public LandingPage(WebDriver driver) 
	{
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	//WebElement userEmail=driver.findElement(By.id("userEmail"));
	//page factory
	@FindBy(id="userEmail")
	WebElement userEmail;
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(id="login")
	WebElement submit;
	@FindBy(css="[class*=flyInOut")
	WebElement errorMessage;
	
	public ProductCatalouge loginApplication(String loginEmail,String loginPassword) 
	{
		userEmail.sendKeys(loginEmail);
		userPassword.sendKeys(loginPassword);
		waitForelementToBeClickable(submit);
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", submit);
		//submit.click();
		
		 ProductCatalouge catalouge= new ProductCatalouge(driver);
		 return catalouge;
	}
	public void goTo() 
	{
		driver.get("https://rahulshettyacademy.com/client/");
	}
	public String getErrorMessage() 
	{
		waitForElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	

}
