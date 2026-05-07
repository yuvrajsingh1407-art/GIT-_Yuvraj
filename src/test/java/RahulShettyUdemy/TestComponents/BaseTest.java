package RahulShettyUdemy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import RahulShettyUdemy.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException
	{
	Properties prop = new Properties();
	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\RahulShettyUdemy\\resources\\GlobalData.properties");
	prop.load(fis);
	String browserName=System.getProperty("browser")!= null ? System.getProperty("browser") 
	: prop.getProperty("browser");
	if (browserName.contains("headless")) {
	    System.setProperty("headless", "true");
	}
	//= prop.getProperty("browser");
	if(browserName.contains("chrome")) 
	{
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver(BrowserOptions.getChromeOptions());
		driver.manage().window().setSize(new Dimension(1440, 900));
	}
	else if (browserName.contains("firefox")) 
	{

		WebDriverManager.firefoxdriver().setup();
		driver= new FirefoxDriver(BrowserOptions.getGetFirefoxOptions());
	}
	else if (browserName.contains("edge")) 
	{

		WebDriverManager.edgedriver().setup();
		driver= new EdgeDriver(BrowserOptions.getEdgeOptions());
	}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	return driver;
	
	}
	public List<HashMap<String, Object>> getJasonDataToMap(String path) throws IOException 
	{
		//read Json To string
		String jsonContent=FileUtils.readFileToString(new File(path),StandardCharsets.UTF_8);
		// String to HashMap -> Jackson Databind 
		ObjectMapper mapper= new ObjectMapper();
		List<HashMap<String, Object>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, Object>>>() {
		});
		return data;
	}
	public String getScreenShot(String testCaseName,WebDriver driver) throws IOException 
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+ "\\reports\\" + testCaseName+ ".png");
		FileUtils.copyFile(src,file);
		return System.getProperty("user.dir")+ "\\reports\\" + testCaseName+ ".png";
		
	}
	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException 
	{
		driver=initializeDriver();
	    landingPage= new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}
	@AfterMethod(alwaysRun = true)
	public void tearDown() 
	{
		driver.quit();
	}
}
