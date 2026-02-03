package test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import files.ReadFiles;
import pages.Loginpage;

public class Login_run extends BaseClass{
	@Test
	public void peforme() throws EncryptedDocumentException, IOException
	{
		Loginpage lp = new Loginpage(driver);
		ReadFiles rf = new ReadFiles();
		int lastrow = rf.getlastrow(ValidExcelFile, Validsheet);
		int lastcolum = rf.getLastColumn(ValidExcelFile, Validsheet);
		for (int i = 1; i <= lastrow; i++) {
			String username1 = rf.readExcel(ValidExcelFile, Validsheet, i, 0);
			String password1 = rf.readExcel(ValidExcelFile, Validsheet, i, 1);
			lp.loginprocess(username1, password1);
			  driver.navigate().refresh();
		}
	}
}
