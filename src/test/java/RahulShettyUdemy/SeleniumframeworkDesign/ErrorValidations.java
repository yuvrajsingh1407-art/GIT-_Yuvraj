package RahulShettyUdemy.SeleniumframeworkDesign;


import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import RahulShettyUdemy.TestComponents.BaseTest;
import RahulShettyUdemy.TestComponents.Retry;
import RahulShettyUdemy.pageobjects.CartPage;
import RahulShettyUdemy.pageobjects.CheckOut;
import RahulShettyUdemy.pageobjects.OrderConfirmation;
import RahulShettyUdemy.pageobjects.ProductCatalouge;

public class ErrorValidations extends BaseTest {
	String emailId="yuvrajsingh1407@gmail.com";
	
	List<String> productsToAdd= Arrays.asList("ZARA COAT 3", "ADIDAS ORIGINAL");
		@Test(groups= {"ErrorHandling"},retryAnalyzer = Retry.class)
		public void submitOrder() throws IOException, InterruptedException {
		
			String password="Stella@412";
		landingPage.loginApplication(emailId, password);
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());	
	}
		@Test(retryAnalyzer=Retry.class)
		public void submitOrderErrorValidation() throws IOException, InterruptedException {
			String password="Stella@4126";
		ProductCatalouge catalouge=landingPage.loginApplication(emailId, password);
		catalouge.addProductTocart(productsToAdd);
		CartPage cartCheckout= catalouge.goToCartPage();
		List<String> actualcartProduct=cartCheckout.verifyCartProductNames();
		actualcartProduct.stream().forEach(System.out::println);
		Assert.assertEquals(actualcartProduct, productsToAdd);
		
		
		
	}
}


