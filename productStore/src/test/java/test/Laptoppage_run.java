package test;

import org.testng.annotations.Test;

import basePackage.BaseClass;
import pages.Laptop;

public class Laptoppage_run extends BaseClass{
	@Test
	public void perform()
	{
		Laptop lap = new Laptop(driver);
		lap.laptopcheck("2017 Dell 15.6 Inch");
	}
}
