package PawanAppium.AutMobilepawan;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

@SuppressWarnings("unused")
public class MisalleneousLandscape6 extends BaseTest {

	@SuppressWarnings("deprecation")
	@Test
	public void MissaLandscapeTest() throws MalformedURLException, InterruptedException {
		
		//adb shell dumpsys window | grep -E 'mCurrentFocus'  -MAC - here anything after / is activity 2nd argument and before / is 1st arguement in activity class
		//adb shell dumpsys window | find "mCurrentFocus"  -Windows
		
		// app package and app activity - if we want to go directly to third, second page of app we use this activity class
		
        Activity activity = new Activity("io.appium.android.apis", "io.appium.android.apis.preference.PreferenceDependencies");
        driver.startActivity(activity);
        // now with above code below lines for pref and pref depen click is not needed direct we go to wifi page
        // but remember this activity class is like not there for new versions it is discarded i think
        
		/*driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		Thread.sleep(1000);
		driver.findElement(AppiumBy.accessibilityId("3. Preference dependencies")).click();*/
        
		driver.findElement(By.id("android:id/checkbox")).click();
		DeviceRotation landscape = new DeviceRotation(0, 0, 90); //using Device rot class we can test mobile apps in landscape mode
		driver.rotate(landscape);  // using this cmd only the screen will rotate 90 deg to landscape mode
		// sometimes this testing is also imp as when we go to landscape mode some buttons dont appear
		
		
		driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
		String alertTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alertTitle, "WiFi settings");
		//copy paste in normal computer
		// in android apps to copy paste we use clipboard - this is called clipboard testing
		driver.setClipboardText("Pawan Wifi");
		
		driver.findElement(By.id("android:id/edit")).sendKeys(driver.getClipboardText());
		driver.pressKey(new KeyEvent(AndroidKey.ENTER));
		driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click(); // here we are using appiumBy coz there is some problem using By with classname in appium
		// to use key board events like clicking back, home, edit , backspace button below code is there
		driver.pressKey(new KeyEvent(AndroidKey.BACK)); // all these android key functions can be done with Keyevent class
		driver.pressKey(new KeyEvent(AndroidKey.HOME));

	}
}
