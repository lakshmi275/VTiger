package testRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_005 extends BaseClass{
	
	@Test(groups={"regression"})
	public void CONT_002() throws EncryptedDocumentException, IOException
	{
		HomePage hp=new HomePage(driver);
		hp.clickOnContactMenu();
		
		ContactsPage cp=new ContactsPage(driver);
		cp.clickOnCreatingNewContactIcon();
		
		String lname=eUtil.getDataFromExcelFile("Contacts", 4, 1);
		String title=eUtil.getDataFromExcelFile("Contacts", 4, 2);
		//Assert.fail();
		String deptname=eUtil.getDataFromExcelFile("Contacts", 4, 3);
		String email=eUtil.getDataFromExcelFile("Contacts", 4, 4);
		String mob=eUtil.getDataFromExcelFile("Contacts", 4, 5);
		
		CreatingNewContactPage cncp= new CreatingNewContactPage(driver);
		cncp.CreateNewContact(lname, title, deptname, email, mob);
		
		
		
	}

}
