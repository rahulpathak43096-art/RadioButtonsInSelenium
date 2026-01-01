package com.HandlingRadioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.Utilites.Helper;

public class RadioButtons {
	public WebDriver driver;

	@Test
	public void RadioButtons() throws InterruptedException {
		driver = Helper.startBrowser("Chrome");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[normalize-space()='Male']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//label[normalize-space()='Female']")).click();
		Thread.sleep(5000);
		driver.quit();
		
	}

}
