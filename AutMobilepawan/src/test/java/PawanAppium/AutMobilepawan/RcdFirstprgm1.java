package PawanAppium.AutMobilepawan;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

@SuppressWarnings("unused")
public class RcdFirstprgm1 extends BaseTest {

	@SuppressWarnings("deprecation")
	@Test
	public void WifiSettingsName() throws MalformedURLException, InterruptedException {
		System.out.println("I installed");

		driver.findElement(By.xpath("//android.widget.Button[@text='I am a VOLUNTEER DRIVER']")).click();
		Thread.sleep(2000);
		//here try to get current url and then send username n pwd
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		driver.findElements(By.xpath("//android.widget.EditText")).get(0).sendKeys("joshi.284pawan@gmail.com");
		Thread.sleep(1000);
		driver.findElements(By.xpath("//android.widget.EditText")).get(1).sendKeys("Redcross@1");
		//WebElement emailId =driver.findElement(By.xpath("//android.widget.EditText"));
		//emailId.click();
		//Thread.sleep(2000);
		//emailId.sendKeys("123hf");
		//Thread.sleep(2000);
		//Actions clicktab = new Actions(driver);
		//clicktab.sendKeys(Keys.TAB).build().perform();
		//Thread.sleep(2000);
		//emailId.sendKeys("1234");
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//android.widget.Button[@text='SIGN IN']/parent::android.widget.EditText")).sendKeys("jkjsf");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//android.widget.Button[@text='SIGN IN']")).isEnabled();
		
		
		

	}
}
