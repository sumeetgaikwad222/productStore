package basePackage;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import files.ReadFiles;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass implements Constant{
	
	protected WebDriver driver;
	@Parameters("browser")
	@BeforeClass
	public void setup(String browser) throws IOException
	{
		ReadFiles rf = new ReadFiles();
		String URL = rf.readConfig(Config, "url");
		
		if (browser.equals("chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();

			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection", false);

			options.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(options);
		}
		else if (browser.equals("edge")) {
			System.setProperty(MSEDGEKey, MSEDGEDriverPath);
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
		driver.get(URL);
	}
	@AfterClass
	public void teardown()
	{
		if (driver != null) {
			driver.quit();
		}
	}
}
