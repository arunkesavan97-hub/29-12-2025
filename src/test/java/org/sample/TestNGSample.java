package org.sample;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGSample {
    
	
	@Test
	private void tc01() {
		System.out.println("Teste case one executed");
	}
	
	@Test
	private void tc06() {
		System.out.println("Teste case two executed");
	}
	
	@Test
	private void tc07() {
		System.out.println("Teste case three executed");
	}
	
	
	@BeforeMethod
	private void tc02() {
		System.out.println("Before method");
	}
	
	@AfterMethod
	private void tc03() {
		System.out.println("After method");
	}
	
	@BeforeClass
 private void tc04() {
	System.out.println("Before class");

}
 
	@AfterClass
private void tc05() {
	System.out.println("After class");

}





}
