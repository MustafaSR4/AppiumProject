package main;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;

import org.openqa.selenium.ScreenOrientation;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.By;

public class MathematicalCalculations extends Parameters {

    Actions action = new Actions();

    @BeforeTest
    public void setUp() throws MalformedURLException {

        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "emulator-5554");
        caps.setCapability("appium:automationName", "UiAutomator2");

        caps.setCapability("appium:appPackage", "com.google.android.calculator");
        caps.setCapability("appium:appActivity", "com.android.calculator2.Calculator");
        caps.setCapability("appium:noReset", true);

        caps.setCapability(
                MobileCapabilityType.APP,
                System.getProperty("user.dir") + File.separator + "App" + File.separator + "calculator.apk"
        );

        var appiumServerUrl = URI.create("http://127.0.0.1:4723/").toURL();

        driver = new AndroidDriver(appiumServerUrl, caps);

        driver.rotate(ScreenOrientation.LANDSCAPE);
    }

    @BeforeMethod
    public void clearBeforeTest() {

        try {
            driver.findElement(By.id("com.google.android.calculator:id/clr")).click();
        } catch (Exception e) {
            try {
                driver.findElement(By.id("com.google.android.calculator:id/del")).click();
            } catch (Exception x) {
                System.out.println("No clear button found");
            }
        }
    }

    @Test(priority = 1)
    public void subtractTwoNumbersTest() {

        action.subtractTwoNumbers("9", "4");

        String actualResult = action.getResult();

        Assert.assertEquals(actualResult, "5");

        action.takeScreenShot();
    }

    @Test(priority = 2)
    public void multiplyTwoNumbersTest() {

        action.multiplyTwoNumbers("6", "7");

        String actualResult = action.getResult();

        Assert.assertEquals(actualResult, "42");

        action.takeScreenShot();
    }

    @Test(priority = 3)
    public void sqrtNumberTest() {

        action.sqrtNumber("9");

        String actualResult = action.getResult();

        Assert.assertEquals(actualResult, "3");

        action.takeScreenShot();
    }

    @Test(priority = 4)
    public void powerTwoNumbersTest() {

        action.powerTwoNumbers("2", "3");

        String actualResult = action.getResult();

        Assert.assertEquals(actualResult, "8");

        action.takeScreenShot();
    }

    @Test(priority = 5)
    public void factorialNumberTest() {

        action.factorialNumber("5");

        String actualResult = action.getResult();

        Assert.assertEquals(actualResult, "120");

        action.takeScreenShot();
    }

    @AfterTest
    public void afterTest() {

        if (driver != null) {
            driver.quit();
        }
    }
}