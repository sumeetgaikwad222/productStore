package test;

import java.io.IOException;

import org.testng.annotations.Test;

import basePackage.BaseClass;
import pages.SliderImages;

public class SliderScreenshots extends BaseClass{
	
	@Test
	public void perform() throws IOException
	{
		SliderImages si = new SliderImages(driver);
		si.images("First slide", "first");
		si.images("Second slide", "second");
		si.images("Third slide", "third");
	}
}
