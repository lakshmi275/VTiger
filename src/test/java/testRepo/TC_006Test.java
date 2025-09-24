package testRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;


public class TC_006Test extends BaseClass {
  
	@Test(groups= {"regression"})
	public void CONT_003() throws EncryptedDocumentException, IOException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnContactMenu();
		
		ContactsPage cp=new ContactsPage(driver);
		cp.clickOnCreatingNewContactIcon();
		
		String lname=eUtil.getDataFromExcelFile("Contacts", 7, 1);
		String deptname=eUtil.getDataFromExcelFile("Contacts", 7, 2);
		String mob=eUtil.getDataFromExcelFile("Contacts", 7, 3);
		String email=eUtil.getDataFromExcelFile("Contacts", 7, 4);
		String mailCity=eUtil.getDataFromExcelFile("Contacts", 7, 5);
		String mailState=eUtil.getDataFromExcelFile("Contacts", 7, 6);
		String mailCountry=eUtil.getDataFromExcelFile("Contacts", 7, 7);
		
		CreatingNewContactPage cncp= new CreatingNewContactPage(driver);
		cncp.CreateNewContact(lname, deptname, mob, email, mailCity, mailState,mailCountry );
		
	}
}
