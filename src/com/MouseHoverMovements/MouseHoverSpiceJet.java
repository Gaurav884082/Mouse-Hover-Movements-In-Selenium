package com.MouseHoverMovements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import Utility.Helper;
import library.Reusability;

public class MouseHoverSpiceJet {
	//SpiceJet
			public static void main(String[] args) throws Exception {
				WebDriver driver =Helper.startBrowser("Chrome");
				driver.manage().deleteAllCookies();
				driver.get("https://www.spicejet.com/");
				
				Reusability.capturesscreenshot(driver, "SpiceJet 1. Landing Page of SpiceJet");
				Actions action = new Actions(driver);
				action.moveToElement(driver.findElement(By.xpath("//body/div[@id='react-root']/div[@id='main-container']/div[@class='css-1dbjc4n r-1niwhzg r-1jgb5lz r-r0h9e2 r-13qz1uu']/div[@class='css-1dbjc4n r-14lw9ot']/div[@class='css-1dbjc4n r-13qz1uu r-1g40b8q']/div[@class='css-1dbjc4n r-184aecr r-18u37iz r-1777fci r-1w50u8q r-184en5c']/div[@class='css-1dbjc4n r-1awozwy r-1kihuf0 r-18u37iz r-1wtj0ep r-dwc677 r-13qz1uu']/div[@class='i-pad-header-overlaped css-1dbjc4n r-kgf08f r-18u37iz']/div[3]/div[1]/div[1]"))).build().perform();
				Thread.sleep(9000);
				driver.findElement(By.xpath("//div[contains(text(),'Passenger Support')]")).click();
				Reusability.capturesscreenshot(driver, "SpiceJet 2. Travel Policies");
				Thread.sleep(9000);
				driver.quit();
			}
}
