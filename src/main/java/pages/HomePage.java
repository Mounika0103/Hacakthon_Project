package pages;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage  {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public HomePage(WebDriver driver){
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	By searchBox = By.id("search");
	
	public void searchFor(String keyword) {
        WebElement sBox = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        sBox.clear();
        sBox.sendKeys(keyword);
        sBox.sendKeys(Keys.ENTER);
    }

}
