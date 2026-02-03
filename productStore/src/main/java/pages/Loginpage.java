package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
	@FindBy(xpath = "(//a[normalize-space()='Log in'])[1]") private WebElement loginlink;
	@FindBy(id = "loginusername") private WebElement usernamefield;
	@FindBy(id = "loginpassword") private WebElement password;
	By loginBtn = By.xpath("//button[text()='Log in']");	
	private WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public Loginpage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
	public void loginprocess(String uname, String pword)
	{
		wait.until(ExpectedConditions.elementToBeClickable(loginlink));
		loginlink.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(usernamefield));
		usernamefield.sendKeys(uname);
		
		wait.until(ExpectedConditions.elementToBeClickable(password));
		password.sendKeys(pword);
		driver.findElement(loginBtn).click();
		
		try {
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        System.out.println("Login alert: " + alert.getText());
	        alert.accept();
	        return; // stop further execution for this iteration
	    } catch (TimeoutException e) {
	        // No alert → login might be successful
	    }
	}
}
