package pages;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SliderImages {
	
	private WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	public SliderImages(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
	}
	
	public void images(String text, String one) throws IOException
	{
		 WebElement ele = driver.findElement(
			        By.xpath("//img[@alt='" + text + "']")
			    );
		 wait.until(ExpectedConditions.visibilityOf(ele));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", ele);
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File loc = new File("./src/test/resources/" + one + ".png");
		Files.copy(src.toPath(), loc.toPath());
	}
}
