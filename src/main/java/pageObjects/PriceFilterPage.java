package pageObjects;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PriceFilterPage {

WebDriver driver;
	By inStockCheckbox=By.xpath("//*[@type='checkbox']");
	By priceFilter=By.tagName("select");
	By itemCard=By.className("hover:shadow-lg");	
	public PriceFilterPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public WebElement getInStockCheckbox() {
		return this.driver.findElement(this.inStockCheckbox);
	}
	public WebElement getPriceFilter() {
		return this.driver.findElement(this.priceFilter);
	}
	public List<WebElement> getItemCard() {
		return this.driver.findElements(this.itemCard);
	}
}
