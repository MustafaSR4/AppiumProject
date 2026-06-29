package main;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Actions extends Parameters {

    void addTwoNumbers(String num1, String num2) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num1)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/op_add")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num2)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/eq")
        )).click();
    }

    void subtractTwoNumbers(String num1, String num2) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num1)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/op_sub")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num2)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/eq")
        )).click();
    }

    void multiplyTwoNumbers(String num1, String num2) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num1)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/op_mul")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num2)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/eq")
        )).click();
    }

    void sqrtNumber(String num1) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/op_sqrt")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num1)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/eq")
        )).click();
    }

    void powerTwoNumbers(String num1, String num2) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num1)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/op_pow")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num2)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/eq")
        )).click();
    }

    void factorialNumber(String num1) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/digit_" + num1)
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/op_fact")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("com.google.android.calculator:id/eq")
        )).click();
    }

    public String getResult() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String result = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("com.google.android.calculator:id/result_final")
        )).getText();

        return result;
    }

    public void takeScreenShot() {

        Random randomNumber = new Random();
        int number = randomNumber.nextInt(1000);

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String destinationPath =
                System.getProperty("user.dir")
                + File.separator
                + "screenshots"
                + File.separator
                + "screenShot"
                + number
                + ".png";

        File finalDestination = new File(destinationPath);

        try {
            FileUtils.copyFile(source, finalDestination);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}