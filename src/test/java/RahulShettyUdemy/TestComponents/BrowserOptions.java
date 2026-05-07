package RahulShettyUdemy.TestComponents;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BrowserOptions {
	private static Map<String, Object> getChromiumPrefs() {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        return prefs;
    }
	private static void applyCommonChromiumOptions(ChromiumOptions<?> options) {
        options.setExperimentalOption("prefs", getChromiumPrefs());
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--remote-allow-origins=*");
     // Add this block to support headless mode for Chrome and Edge
        String headless = System.getProperty("headless");
        if (headless != null ){//&& headless.contains("true")) {
            options.addArguments("headless");
            options.addArguments("disable-dev-shm-usage"); 
            options.addArguments("no-sandbox");
            options.addArguments("window-size=1440,900");
            options.addArguments("disable-gpu");
        }
        
    }
	public static ChromeOptions getChromeOptions() {
	ChromeOptions option = new ChromeOptions();
	applyCommonChromiumOptions(option);
	
	return option;
	}
	public static EdgeOptions getEdgeOptions() {
		EdgeOptions option = new EdgeOptions();
		applyCommonChromiumOptions(option);
		return option;
		}
	public static FirefoxOptions getGetFirefoxOptions() {
		
		FirefoxOptions option = new FirefoxOptions();
		option.addPreference("dom.webnotifications.enabled", false); // Disables notifications
        option.addPreference("signon.rememberSignons", false);       // Disables password manager
     // Add this block for Firefox headless support
        String headless = System.getProperty("headless");
        if (headless != null && headless.equalsIgnoreCase("true")) {
            option.addArguments("-headless");
        }
		return option;
		}

}
