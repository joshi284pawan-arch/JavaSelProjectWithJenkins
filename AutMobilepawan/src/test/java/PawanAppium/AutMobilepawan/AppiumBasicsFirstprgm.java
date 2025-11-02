package PawanAppium.AutMobilepawan;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

@SuppressWarnings("unused")
public class AppiumBasicsFirstprgm extends BaseTest {

	@SuppressWarnings("deprecation")
	@Test
	public void WifiSettingsName() throws MalformedURLException, InterruptedException {

		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.accessibilityId("3. Preference dependencies")).click();
		driver.findElement(By.id("android:id/checkbox")).click();
		driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
		String alertTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alertTitle, "WiFi settings");
		
		driver.findElement(By.id("android:id/edit")).sendKeys("Pawan Wifi");
		driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click(); // here we are using appiumBy coz there is some problem using By with classname in appium
		

	}
}
