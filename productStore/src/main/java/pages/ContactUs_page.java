package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class ContactUs_page {
	private WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public ContactUs_page(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(partialLinkText = "Contact") private WebElement contactuslink;
	@FindBy(xpath = "(//button[normalize-space()='Send message'])[1]") private WebElement sendmessagebutton;
	@FindBy(xpath = "(//button[@type='button'][normalize-space()='Close'])[1]") private WebElement closebutton;
	
	public WebElement getbyid(String id)
	{
		return driver.findElement(By.id(id));
	}
	public void sendmessage(String email, String name , String message)
	{
		contactuslink.click();
		WebElement emails = getbyid("recipient-email");
		wait.until(ExpectedConditions.elementToBeClickable(emails));
		emails.sendKeys(email);
		
		WebElement names = getbyid("recipient-name");
		wait.until(ExpectedConditions.elementToBeClickable(names));
		names.sendKeys(name);
		
		
		WebElement messages = getbyid("message-text");
		wait.until(ExpectedConditions.elementToBeClickable(messages));
		messages.sendKeys(message);
		
		wait.until(ExpectedConditions.elementToBeClickable(sendmessagebutton)).click();
		try {
			driver.switchTo().alert().accept();
		} catch (NoAlertPresentException e) {
			// TODO: handle exception
		}
	}
}
