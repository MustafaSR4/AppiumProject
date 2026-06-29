package main;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class CalculatorOperations extends Parameters {

	@BeforeTest
	public void setUp() {
			
		caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
		caps.setCapability(MobileCapabilityType.DEVICE_NAME, "Mustafa");
		caps.setCapability("appium:automationName", "UiAutomator2");
		caps.setCapability(MobileCapabilityType.APP, System.getProperty("user.dir")+ File.separator + "App" +  File.separator + "calculator.apk");
	}
	
	@Test
	public void addTwoNumbers() throws MalformedURLException {
		var appiumServerUrl = URI.create("http://127.0.0.1:4723/").toURL();
		driver = new AndroidDriver(appiumServerUrl,caps);	
		Actions action = new Actions();
			action.addTwoNumbers("5", "9");
			action.addTwoNumbers("4", "7");

			action.takeScreenShot();
		
	}
	
	
	
	@AfterTest
	public void afterTest() {
			
	}
}
