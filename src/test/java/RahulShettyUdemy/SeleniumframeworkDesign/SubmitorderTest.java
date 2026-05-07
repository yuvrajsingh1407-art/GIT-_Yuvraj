package RahulShettyUdemy.SeleniumframeworkDesign;


import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import RahulShettyUdemy.TestComponents.BaseTest;
import RahulShettyUdemy.pageobjects.CartPage;
import RahulShettyUdemy.pageobjects.CheckOut;
import RahulShettyUdemy.pageobjects.OrderConfirmation;
import RahulShettyUdemy.pageobjects.OrdersPage;
import RahulShettyUdemy.pageobjects.ProductCatalouge;

public class SubmitorderTest extends BaseTest {
	
		@Test(dataProvider="getData", groups= {"Purchase"})
		public void submitOrder(HashMap<String,Object> values) throws IOException, InterruptedException {
			String email = values.get("email").toString();
		    String password = values.get("password").toString();
		    String country = values.get("country").toString();
		    
		    @SuppressWarnings("unchecked")
		    List<String> products = (List<String>) values.get("products");
		ProductCatalouge catalouge=landingPage.loginApplication(email,password);
		catalouge.addProductTocart(products);
		CartPage cartCheckout= catalouge.goToCartPage();
		List<String> actualcartProduct=cartCheckout.verifyCartProductNames();
		Assert.assertEquals(actualcartProduct, products);
		CheckOut placeOrder=cartCheckout.letsCheckout();
		placeOrder.selectCountry(country);
		Assert.assertTrue(placeOrder.SelectedCountry().equalsIgnoreCase(country), "Wrong Country Selected.");
		OrderConfirmation confirmOrder= placeOrder.cartCheckOut();
		Assert.assertTrue(confirmOrder.getConfirmedMessage().equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
		// To verify product is displaying in orders page
		@Test(dataProvider="getData",dependsOnMethods= {"submitOrder()"})
		public void OrderHistoryTest(HashMap<String,Object> values) 
		{
			
				String email = values.get("email").toString();
			    String password = values.get("password").toString();
			    String country = values.get("country").toString();
			    
			    @SuppressWarnings("unchecked")
			    List<String> products = (List<String>) values.get("products");

			ProductCatalouge catalouge=landingPage.loginApplication(email, password);
			OrdersPage orderpage=catalouge.goToOrdersPage();
			Assert.assertTrue(orderpage.VerifyOrderDisplay(products));
			System.out.println("I am executed");
		}
		
		
	@DataProvider
	public Object[][] getData() throws IOException
	{ 	String path= System.getProperty("user.dir")+"\\src\\test\\java\\RahulShettyUdemy\\data\\PurchaseOrder.json";
	List<HashMap<String, Object>> data= getJasonDataToMap(path);
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
//	@DataProvider
//	public Object[][] getData() 
//	{
//		List<String> productsToAdd = Arrays.asList("ZARA COAT 3", "ADIDAS ORIGINAL");
//		List<String> productsToAdd1 = Arrays.asList("IPHONE 13 PRO");
//		HashMap<String, Object> map= new HashMap<String,Object>();
//		map.put("emailId","yuvrajsingh1407@gmail.com" );
//		map.put("password","Stella@4126" );
//		map.put("products", productsToAdd);
//		map.put("country", "india");
//		HashMap<String, Object> map1= new HashMap<String,Object>();
//		map1.put("emailId","monika0509@gmail.com" );
//		map1.put("password","Monika@123" );
//		map1.put("products", productsToAdd1);
//		map1.put("country", "Australia");
//		return new Object[][] {{map},{map1}};
//	}
}


