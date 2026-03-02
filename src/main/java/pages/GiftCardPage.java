package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GiftCardPage {
	WebDriver driver;
	WebDriverWait wait;
	
	public GiftCardPage(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	By GcPage=By.xpath("//a[contains(@class, 'text-sm') and contains(text(), 'GIFT CARDS')]");
	
	public void scrollTo() {
	WebElement filters = wait.until(ExpectedConditions.visibilityOfElementLocated(GcPage));
	
	 ((JavascriptExecutor) driver).executeScript(
               "arguments[0].scrollIntoView({block: 'center'});", filters
           );
	 filters.click();
	}
	public void clickGiftCard() {
		WebElement clickGC = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class, 'text-sm') and contains(text(), 'GIFT CARDS')]")));
		clickGC.click();
	}
}