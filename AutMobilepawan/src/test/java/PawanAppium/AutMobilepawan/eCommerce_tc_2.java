package PawanAppium.AutMobilepawan;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class eCommerce_tc_2 extends BaseTest{

	@Test
	public void Fillform() throws InterruptedException
	{
		//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Pawan Hero");
		driver.hideKeyboard(); // this m/d is used to hide the keyboard in appium
		driver.findElement(By.xpath("//android.widget.RadioButton[@text='Female']")).click();
		driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Argentina\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text='Argentina']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		Thread.sleep(2000);
		
		//Toast messages - are like error msgs in appium and it is v.difficult to take the screenshots for this toast msgs
		//- and so we cannot grab elements for toast msgs using appium inspector
		//android.widget.Toast - whoever wants a toast msg in android apps they are forced to use this tagname
     String Toastmsg = driver.findElement(By.xpath("//android.widget.Toast")).getAttribute("name"); // here getText does not and in toast msgs attribute name always has the msg so we are using this
     Assert.assertEquals(Toastmsg, "Please enter your name");

	}
}
