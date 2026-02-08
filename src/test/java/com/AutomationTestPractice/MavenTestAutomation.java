/*
 * 1. Create Maven Project 
 * 2. Add TestNG Framework 
 * 3. Exceute the scripts based on the priority 
 * 4. Run and validate through jenkins 
 * 5. Create test result using Test Analyzer or using Allure Reports 
 * 6. Push code to git
 */

package com.AutomationTestPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MavenTestAutomation {

	WebDriver driver;
	String ChromeBaseUrl = "https://www.selenium.dev/downloads/";
	String FirefoxBaseUrl = "https://www.hollandandbarrett.com/";
	String EdgeBaseUrl = "https://testng.org/";
	
	@Test (priority = 2)
	public void ChromeBrowserTest() {
		driver = new ChromeDriver();
		driver.get(ChromeBaseUrl);
		driver.manage().window().maximize();
		
		String expectedTitle = "Downloads | Selenium";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		System.out.println("Current URL: " + url);
		System.out.println("URL Length: " + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title Matched: Test Script Passed: Did a Wonderful Job....!");
		} else {
			System.out.println("Title Not Matched!!");
		}
		
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();
		if (actualURL.equals(expectedURL)) {
			System.out.println("URL Matched....!");
		} else {
			System.out.println("URL not matched...!");
		}
		driver.quit();
	}
	
	@Test (priority = 1)
	public void FirefoxBrowserTest() {
		driver = new FirefoxDriver();
		driver.get(FirefoxBaseUrl);
		driver.manage().window().maximize();
		
		String expectedTitle = "Holland & Barrett - The UK's Leading Health & Wellness Store";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		System.out.println("Current URL: " + url);
		System.out.println("URL Length: " + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title Matched: Test Script Passed: Did a Wonderful Job....!");
		} else {
			System.out.println("Title Not Matched!!");
		}
		
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();
		if (actualURL.equals(expectedURL)) {
			System.out.println("URL Matched....!");
		} else {
			System.out.println("URL not matched...!");
		}
		driver.quit();
	}
	
	@Test (priority = 0)
	public void EdgeBrowserTest() {
		driver = new EdgeDriver();
		driver.get(EdgeBaseUrl);
		driver.manage().window().maximize();
		
		String expectedTitle = "TestNG Documentation";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		System.out.println("Current URL: " + url);
		System.out.println("URL Length: " + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title Matched: Test Script Passed: Did a Wonderful Job....!");
		} else {
			System.out.println("Title Not Matched!!");
		}
		
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();
		if (actualURL.equals(expectedURL)) {
			System.out.println("URL Matched....!");
		} else {
			System.out.println("URL not matched...!");
		}
		driver.quit();
	}
	
	
}
