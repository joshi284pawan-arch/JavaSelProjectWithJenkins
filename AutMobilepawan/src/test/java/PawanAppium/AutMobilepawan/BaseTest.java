package PawanAppium.AutMobilepawan;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest {

	public AndroidDriver driver;
	public AppiumDriverLocalService service;

	@BeforeClass
	public void ConfigureAppium() throws MalformedURLException {
		// code to start appium server through program and not using cmd

		service = new AppiumServiceBuilder()
				.withAppiumJS(
						new File("C:\\Users\\Admin\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		service.start(); // if we comment this step then we give command appium in cmd an

		// Android driver for android, ios driver for ios devices

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("PawanEmulator");
		//options.setApp("C:\\Users\\Admin\\eclipse-workspace\\AutMobilepawan\\src\\test\\java\\resources\\ApiDemos-debug.apk");
		//options.setApp("C:\\Users\\Admin\\eclipse-workspace\\AutMobilepawan\\src\\test\\java\\resources\\General-Store.apk");
		options.setApp("C:\\Users\\Admin\\eclipse-workspace\\AutMobilepawan\\src\\test\\java\\resources\\RedCrossDeliversDev.apk");
		options.setAutomationName("UiAutomator2").setPlatformName("android");
		options.setCapability("autoGrantPermissions", true);
		options.setCapability("noReset", true);
		

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		

		// above lines are to start appium server declare ui automator and open the
		// application only
		// Automation code we write below
	}
	public void longPressAction(WebElement ele)
	{
		((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement)ele).getId(),
				"duration",2000));
	}
	
	public void ScrollToEndAction() {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));
	}
public void swipeAction(WebElement ele, String direction) {
	((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
			"elementId", ((RemoteWebElement)ele).getId(),
		   
		    "direction", "left", // here for swipe direction is mandatory as user has to swipe left, right, up or down
		    "percent", 0.75
		));
	
}
	
	@AfterClass
	public void CloseBrowser() {
		service.stop();
		driver.quit();
		
	}
}
