package org.pawanframework.pageObjects.android;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class formPage {
	AndroidDriver driver;

	//driver.findElement(By.xpath("//android.widget.Button[@text='I am a VOLUNTEER DRIVER']")).click();
	
	public formPage(AndroidDriver driver)
	{

		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="//android.widget.Button[@text='I am a VOLUNTEER DRIVER']")
	private WebElement imVolunteerDriver;
	
	@AndroidFindBy(xpath="//android.widget.EditText)).get(0)")
	private WebElement userName;
	
	@AndroidFindBy(xpath="//android.widget.EditText)).get(1)")
	private WebElement passWord;
	
	@AndroidFindBy(xpath="//android.widget.Button[@text='SIGN IN']")
	private WebElement signIn;
	
	
	

}
