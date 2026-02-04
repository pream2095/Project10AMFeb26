package org.base;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static  void chromeBrowser() {
		 driver=new ChromeDriver();
		
	}
	public static  void urlLaunch (String url) {
		driver.get(url);
		driver.manage().window().maximize();
		
	}
	public static  void implicitlyWait(int a) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(a));

	}
	public static  void sendKeys(WebElement e ,String value) {
		e.sendKeys(value);
	
	}
	public static  void click(WebElement e) {
		e.click();
		
	}
	public static  String getCurrentUrl() {
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
				
	}
	public static String getTitle() {
		String title = driver.getTitle();
		return title;
		
	}
	public static void quit() {
		driver.quit();
		
	}
	public static String getText(WebElement e) {
		String text = e.getText();
		return text;
		

	}
	public static String getAttribut(WebElement e) {
		String attribute = e.getAttribute("value");
		return attribute;
		
	}
	public static void moveToElement(WebElement target) {
		Actions a=new Actions(driver);
		a.moveToElement(target).perform();

	}
	public static void dragAndDrop(WebElement src, WebElement tar) {
		Actions a= new Actions(driver);
		a.dragAndDrop(src, tar);
		
	}
	public static void selectByIndex(WebElement e ,int index) {
		Select s= new Select(e);
		s.selectByIndex(index);
		
	}
	public static void acceptAlert() {
		Alert a = driver.switchTo().alert();
		a.accept();
		
	}
	public static WebDriver browserLaunch(String bname) {
		if (bname.equals("chrome")) {
			 driver=new ChromeDriver();
		}
		else if (bname.equals("firefox")) {
			 driver=new FirefoxDriver();
		}
		else if (bname.equals("Edge")) {
			 driver=new EdgeDriver();
			
		}
        return driver;
	}
	public static WebDriver browserLaunch1(String name) {
		switch (name) {
		case "chrome":
			 driver=new ChromeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
		case "edge":
			 driver=new EdgeDriver();
			 break;

			
		}
		return driver;
		

	}
	
	}
	
	
	
	
	


