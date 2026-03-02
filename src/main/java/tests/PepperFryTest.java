package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverSetup;
import pages.BookShelvesPage;
import pages.HomePage;
import utils.ConfigReader;
 
public class PepperFryTest {
	public static void main(String[] args) {
		
		WebDriver driver = DriverSetup.getDriver();
        driver.get(ConfigReader.getProperty("baseUrl"));
        driver.manage().window().maximize();
        System.out.println("Opened Pepperfry site "+ driver.getCurrentUrl());
        
        Actions actions = new Actions(driver);
        
        actions.keyDown(Keys.CONTROL).sendKeys(Keys.SUBTRACT).keyUp(Keys.CONTROL).perform();
        actions.keyDown(Keys.CONTROL).sendKeys(Keys.SUBTRACT).keyUp(Keys.CONTROL).perform(); // repeat twice for stronger zoom-out // Step 2: Wait for close button and click
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        WebElement closeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.close-modal")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
        System.out.println(" ");
        System.out.println("Popup closed"); // Step 3: Reset zoom back to normal (100%)
        
        JavascriptExecutor js = (JavascriptExecutor) driver; js.executeScript("document.body.style.zoom='1.0'");
        System.out.println(" ");
        System.out.println("Zoom reset to normal");
        
        HomePage home = new HomePage(driver);
        home.searchFor("Book Shelves");
        System.out.println(" ");
        System.out.println("Searched for Bookshelves");
        
        BookShelvesPage shelves= new BookShelvesPage(driver);
        shelves.scrollTo();
        
        shelves.clickPrice();
        
        shelves.adjustPrice();
        
        shelves.clickApply();
        
        shelves.options();
        
        System.out.println(" ");
        System.out.println("First 3 products are:");
        List<String> products=shelves.displayItems();
        for(String s:products) {
        	System.out.println(s);
        }
        
        System.out.println(" ");
        System.out.println("From Collections, retrieved all sub-menu items");
        List<String> collectionNames=shelves.displayCollections();
        for(String c:collectionNames) {
        	if(!c.isBlank()) {
        		System.out.println(c);
        	}
        }
        
        shelves.closeMoreFilters();
        System.out.println(" ");
        System.out.println("Closed the filters");
   }
}