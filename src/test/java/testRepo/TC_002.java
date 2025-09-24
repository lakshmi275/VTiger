package testRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewContactPage;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;


public class TC_002 extends BaseClass {
	@Test(groups= {"sanity"})
	
	public void LE_002() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeads();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		
		String lName=eUtil.getDataFromExcelFile("Lead", 4, 1);
		String company=eUtil.getDataFromExcelFile("Lead", 4, 2);
		String leadSource=eUtil.getDataFromExcelFile("Lead", 4, 3);
		String emp=eUtil.getDataFromExcelFile("Lead", 4, 4);
		String mobile=eUtil.getDataFromExcelFile("Lead", 4, 5);
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		cnlp.createNewLead(lName, company, leadSource, emp, mobile);

	} 
}
