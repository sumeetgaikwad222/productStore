package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Laptop {
	private WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public Laptop(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath ="//a[@id='itemc'][2]") private WebElement laptoplink;
	@FindBy(xpath = "(//img)") private WebElement clickonimage;
	public void laptopcheck(String laptopname)
	{
		wait.until(driver -> laptoplink.isDisplayed());
		laptoplink.click();
		By alllaptopproducts1 = By.xpath("//a[normalize-space()='"+laptopname+"']");
		List<WebElement> alllaptopproducts = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(alllaptopproducts1));
		for(WebElement text:alllaptopproducts)
		{
			if (text.getText().contains(laptopname)) {
				wait.until(ExpectedConditions.elementToBeClickable(text));
				js.executeScript("arguments[0].scrollIntoView({block:'center'})", text);
				System.out.println(text.getText());
				text.click();
				break;
			}
		}
	}
}
