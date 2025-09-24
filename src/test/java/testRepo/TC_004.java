package testRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_004 extends BaseClass {

	@Test(groups= {"sanity"})
	public void CONT_001() throws EncryptedDocumentException, IOException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnContactMenu();
		
		ContactsPage cp=new ContactsPage(driver);
		cp.clickOnCreatingNewContactIcon();
		
		String fname=eUtil.getDataFromExcelFile("Contacts", 1, 1);
		String lname=eUtil.getDataFromExcelFile("Contacts", 1, 2);
		//String orgName=eUtil.getDataFromExcelFile("Contacts", 1, 3);
		
		CreatingNewContactPage cncp= new CreatingNewContactPage(driver);
		cncp.CreateNewContact(driver,fname, lname);
		
	}
}
