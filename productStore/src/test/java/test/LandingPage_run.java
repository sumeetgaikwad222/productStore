package test;

import org.testng.annotations.Test;

import basePackage.BaseClass;
import pages.LandingPage;

public class LandingPage_run extends BaseClass{
	@Test
	public void perform()
	{
		LandingPage lp = new LandingPage(driver);
		
		lp.getprices("$700");
		
	}
}
