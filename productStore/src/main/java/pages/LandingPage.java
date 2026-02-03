package pages;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage {

	private WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public LandingPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath ="//a[@class='hrefch']")private List<WebElement> productnames;
	@FindBy(xpath = "//h4[@class='card-title']/following-sibling::h5") private List<WebElement> prices;
	
	public void clickonproduct(String name)
	{
		
		for(WebElement text : productnames)
		{
			String products = text.getText();
			if (products.contains(name)) {
				wait.until(driver -> text.isDisplayed());
				wait.until(ExpectedConditions.elementToBeClickable(text));
				js.executeScript("arguments[0].scrollIntoView({block : 'center'});", text);
				js.executeScript("window.scrollBy(0, 500);");
				text.click();
				break;
			}
		}
	}
	public void getprices(String actprice) {

	    List<WebElement> priceList =
	        driver.findElements(By.xpath("//h4[@class='card-title']/following-sibling::h5"));

	    for (int i = 0; i < priceList.size(); i++) {

	        WebElement price = priceList.get(i);
	        String priceText = price.getText();

	        if (priceText.equals(actprice)) {
	            System.out.println(priceText);

	            WebElement product =
	                driver.findElement(By.xpath(
	                    "(//h4[@class='card-title']/a)[" + (i + 1) + "]"
	                ));

	            wait.until(ExpectedConditions.elementToBeClickable(product));
	            js.executeScript("arguments[0].scrollIntoView({block:'center'});", product);
	            product.click();
	            break;
	        }
	    }
	}

	
}
