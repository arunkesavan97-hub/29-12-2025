package org.sample;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitSample {
	
	 public static WebDriver driver;

	@Test
	public  void tc01() throws InterruptedException {
		driver.findElement(By.id("email")).sendKeys("arunkesavan97@gmail");
		driver.findElement(By.id("pass")).sendKeys("123456");
		driver.findElement(By.name("login")).click();
		Thread.sleep(5000);
	}
	
	@BeforeClass
	public static void tc03() {
		 driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");

	}

	@AfterClass
	public static void tc02() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();

	}

	@Before
	public void tc05() {
		driver.manage().window().maximize(); 

	}

	@After
	public void tc04() throws IOException {
		TakesScreenshot ts=(TakesScreenshot) driver;
		
	File source = ts.getScreenshotAs(OutputType.FILE);
 File target=new File("C:\\New\\facebook.jpeg");
 FileUtils.copyFile(source, target);
	
	}

}
















