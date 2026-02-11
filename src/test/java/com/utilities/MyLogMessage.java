package com.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class MyLogMessage {
	public static void main(String[] args) {
   Logger log= (Logger) LogManager.getLogger(MyLogMessage.class);
   
   WebDriver driver= new ChromeDriver();
   log.info("Open Chrome Browser");
   
   driver.get("https://www.flipkart.com/");
   log.info("Open URL on Chrome Browser");
   
   driver.findElement(By.name("q")).sendKeys("Laptop",Keys.ENTER);
   log.info("Finding Product in Search TextBox");
   
   driver.quit();
   log.info("driver.closed");
   
		
	}

}
