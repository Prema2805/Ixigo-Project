package pages;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import objectrepository.Locators;
import parameters.reporter;

public class loginpage {

	WebDriver driver;
	WebDriverWait wait;
	ExtentTest extTest;

	public loginpage(WebDriver driver, ExtentTest extTest) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.extTest = extTest;
	}

	public void clickLoginButton() {
		wait.until(ExpectedConditions.elementToBeClickable(Locators.loginbutton)).click();

	}

	public boolean enterMobileNumber(String mobile) {
		clickLoginButton();
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.mobile)).sendKeys(mobile);
			reporter.generateReport(driver, extTest, Status.PASS, "Mobile number entered");
			return true;
		} catch (Exception e) {
			reporter.generateReport(driver, extTest, Status.FAIL, "Failed to enter mobile number");
			return false;
		}
	}

	public boolean clickContinueForMobile() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(Locators.continuebutton)).click();
			reporter.generateReport(driver, extTest, Status.PASS, "Clicked Continue for mobile");
			return true;
		} catch (Exception e) {
			reporter.generateReport(driver, extTest, Status.FAIL, "Failed to click Continue");
			return false;
		}
	}

	public boolean enterOtpManually() {
		try {
			System.out.print("Enter OTP from SMS: ");
			java.util.Scanner sc = new java.util.Scanner(System.in);
			String otp = sc.nextLine();
			sc.close();
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.otpInputs)).sendKeys(otp);
			reporter.generateReport(driver, extTest, Status.PASS, "OTP entered");
			return true;
		} catch (Exception e) {
			reporter.generateReport(driver, extTest, Status.FAIL, "Failed to enter OTP");
			return false;
		}
	}

	public boolean navigatedpage() {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='One Way']")));
			reporter.generateReport(driver, extTest, Status.PASS, "Flight details displayed");
			return true;
		} catch (TimeoutException te) {
			reporter.generateReport(driver, extTest, Status.FAIL, "Navigation failed");
			return false;
		}

	}

	public void invalidnumber(String number) {
		clickLoginButton();
		WebElement mobileInput = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.mobile));
		mobileInput.clear();
		mobileInput.sendKeys(number);
	}

	public void verifyErrorMessage(String expectedMessage) {
		WebElement errorMsg = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[text()='Please enter a valid phone number']")));
		Assert.assertTrue(errorMsg.isDisplayed(), "Please enter a valid phone number");
	}
	
}