package pages;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;


public class Authentication {
	private WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public Authentication(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "(//button[normalize-space()='Sign up'])[1]") private WebElement signupbutton;
	public WebElement getbyid(String id)
	{
		WebElement element = driver.findElement(By.id(id));
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element));
		return element;
	}
	public void signup(String usname, String pword) {

	    // Open signup modal
	    WebElement signupLink = getbyid("signin2");
	    wait.until(ExpectedConditions.elementToBeClickable(signupLink)).click();

	    // Fill form
	    getbyid("sign-username").sendKeys(usname);
	    getbyid("sign-password").sendKeys(pword);

	    // Click signup button
	    wait.until(ExpectedConditions.elementToBeClickable(signupbutton)).click();

	    // Handle alert if present
	    try {
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        System.out.println("Signup alert: " + alert.getText());
	        alert.accept();
	    } catch (TimeoutException e) {
	        // No alert
	    }
	}

}
