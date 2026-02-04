package org.lang;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLaunch extends BaseClass {
	
	public static void main(String[] args) {
		chromeBrowser();
		 
		//driver.get("https://www.facebook.com/");
		
		
		browserLaunch("https://www.facebook.com/");
		
		
		//WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		//driver.get("https://www.facebook.com/");
		
		//WebElement txtusername = driver.findElement(By.id("email"));
		//txtusername.sendKeys("prem2308@gmail.com");
		
		//WebElement txtpassword = driver.findElement(By.id("pass"));
		//txtpassword.sendKeys("12345");
		
		//WebElement btnlogin = driver.findElement(By.name("login"));
		//btnlogin.click();
		
		
		
		
		
	}

}
