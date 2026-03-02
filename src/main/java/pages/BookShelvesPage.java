package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookShelvesPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public BookShelvesPage(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	By moreFiltersBtn=By.xpath("//span[contains(text(),'More Filters')]");
	
	public void scrollTo() {
	WebElement filters = wait.until(ExpectedConditions.visibilityOfElementLocated(moreFiltersBtn));
	
	 ((JavascriptExecutor) driver).executeScript(
               "arguments[0].scrollIntoView({block: 'center'});", filters
           );
	 filters.click();
	}
	public void clickPrice() {
		WebElement fPrice = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//accordion-group[2]//h4")));
		fPrice.click();
	}
	
	public void adjustPrice() {
		 
	    // Target slider input (max price)
	    By maxSliderBy = By.xpath("//input[@formcontrolname='max']");
	 
	    // Use presence (NOT visibility) because slider is hidden
	    WebElement maxSlider = wait.until(ExpectedConditions.presenceOfElementLocated(maxSliderBy));
	 
	    System.out.println("Before: " + maxSlider.getAttribute("value"));
	 
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	 
	    // Set EXACT value = 15000 AND fire ALL events Angular listens to
	    js.executeScript(
	        "var el = arguments[0];" +
	        "el.value = 15000;" +   // Directly set target value
	        "el.dispatchEvent(new Event('input', { bubbles: true }));" +
	        "el.dispatchEvent(new Event('change', { bubbles: true }));" +
	        "el.dispatchEvent(new Event('blur', { bubbles: true }));" +
	        "el.dispatchEvent(new KeyboardEvent('keyup', {bubbles:true,key:'Enter'}));" +
	        "el.dispatchEvent(new MouseEvent('mouseup', {bubbles:true}));",
	        maxSlider
	    );
	 
	    try { Thread.sleep(700); } catch (Exception ignored) {}
	 
	    System.out.println("After: " + maxSlider.getAttribute("value"));
	}
	
	public void clickApply() {
		WebElement apply = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='APPLY']")));
		apply.click();
	}
	
	public void options() {
		WebElement apply = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@title='Modern Book Shelves']")));
		apply.click();
	}
	
	public List<String> displayItems() {
	    List<String> listOfProducts = new ArrayList<>();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    List<WebElement> products = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(
	            By.xpath("//h2[contains(@class,'product-name')]")
	        )
	    );

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Print only the first 3 products
	    for (int i = 0; i < Math.min(3, products.size()); i++) {
	        WebElement product = products.get(i);

	        // Scroll into view
	        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", product);

	        // Get text and add to list
	        String productName = product.getText();
	        listOfProducts.add(productName);
	    }

	    return listOfProducts;
	}
	
	public List<String> displayCollections() {

	    // Click on More Filters
	    WebElement filters = wait.until(ExpectedConditions.visibilityOfElementLocated(moreFiltersBtn));
	    filters.click();

	    // Click on Collections accordion
	    WebElement collectionsTab = wait.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//accordion-heading[contains(text(),'Collections')]")
	        )
	    );
	    collectionsTab.click();

	    // Wait for labels
	    List<WebElement> labels = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(
	            By.xpath("//input[@type='checkbox']/following-sibling::label")
	        )
	    );

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    List<String> collectionNames = new ArrayList<>();

	    // Scroll each label into view and add text to list
	    for (WebElement label : labels) {
	        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", label);
	        collectionNames.add(label.getText());
	    }

	    return collectionNames;
	}
	
	public void closeMoreFilters() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Locate the close button by its class
	    WebElement closeBtn = wait.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//a[contains(@class,'drawer-close')]")
	        )
	    );

	    // Click the close button
	    closeBtn.click();
	}
}
