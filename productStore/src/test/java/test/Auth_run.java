package test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import files.ReadFiles;
import pages.Authentication;

public class Auth_run extends BaseClass{
	@Test
	public void performtest() throws EncryptedDocumentException, IOException
	{
		Authentication au = new Authentication(driver);
		ReadFiles rf = new ReadFiles();
		int lastrow = rf.getlastrow(ValidExcelFile, Validsheet);
		
		for (int i = 1; i <= lastrow	; i++) {
			String uname = rf.readExcel(ValidExcelFile, Validsheet, i, 0);
			String pss = rf.readExcel(ValidExcelFile, Validsheet	, i	, 1);
			au.signup(uname, pss);
			driver.navigate().refresh();
		}
	}
}
