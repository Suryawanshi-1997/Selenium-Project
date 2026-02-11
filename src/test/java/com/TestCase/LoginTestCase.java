package com.TestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.utilities.ReadExcelData;

public class LoginTestCase {
	WebDriver driver;

	@BeforeMethod
	void setUp() {
		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");
		driver.manage().window().maximize();
	}

	@Test(dataProvider = "LoginTestData")
	void TestLogin(String Email, String Password, String isStatus) {
		driver.findElement(By.id("login-username")).sendKeys(Email);
		driver.findElement(By.name("password")).sendKeys(Password);
		driver.findElement(By.id("login-remember")).click();
		driver.findElement(By.xpath("//button[@name='submit']")).click();

		if (isStatus.equalsIgnoreCase("TRUE")) {
			Assert.assertTrue(driver.getCurrentUrl().contains("account"));
		} else if (isStatus.equalsIgnoreCase("FALSE")) {

		}
	}

	@DataProvider(name = "LoginTestData")
	public String[][] testData() throws Exception {
		return ReadExcelData.readExcel();
	}

}
