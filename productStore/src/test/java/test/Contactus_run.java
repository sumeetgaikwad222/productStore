package test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import files.ReadFiles;
import pages.ContactUs_page;

public class Contactus_run extends BaseClass{
	@Test
	public void perform() throws EncryptedDocumentException, IOException
	{
		ContactUs_page con = new ContactUs_page(driver);
		ReadFiles rf = new ReadFiles();
		
		int lastrow = rf.getlastrow(ValidExcelFile, "message");
		for (int i = 1; i <=lastrow; i++) {
			String emails = rf.readExcel(ValidExcelFile, "message", i, 0);
			String names = rf.readExcel(ValidExcelFile, "message", i, 1);
			String message = rf.readExcel(ValidExcelFile, "message", i, 2);
			con.sendmessage(emails, names, message);
		}
	}
}
