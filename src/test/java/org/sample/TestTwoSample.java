package org.sample;

import java.io.IOException;

public class TestTwoSample extends BaseClass {

	public static void main(String[] args) throws IOException {
		
		BrowserLaunch("chrome");
		loadurl("https://www.facebook.com/");
		maximize();
		findElement("id","email").sendKeys("arunkesavan97@gmail.com");
		findElement("id","pass").sendKeys("123456");
		findElement("name", "login").click();
		screenshot("C:\\New\\base.png");
	}
}
 