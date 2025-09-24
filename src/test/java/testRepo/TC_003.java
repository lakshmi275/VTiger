package testRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

//paste from copyqualified name from Listenersimplementation
@Listeners(genericUtility.Listenersimplementation.class)
public class TC_003 extends BaseClass{
	@Test (groups= {"smoke","regression"})
	
	public void LE_003() throws EncryptedDocumentException, IOException 
	{
		    HomePage homepg= new HomePage(driver);
			homepg.clickOnLeads();
			
			LeadsPage leadPage=new LeadsPage(driver);
			leadPage.clickOnCreateNewLeadIcon();
			
			String lName=eUtil.getDataFromExcelFile("Lead", 7, 1);
			String company=eUtil.getDataFromExcelFile("Lead", 7, 2);
			String title=eUtil.getDataFromExcelFile("Lead", 7, 3);
			String email=eUtil.getDataFromExcelFile("Lead", 7, 4);
			String country=eUtil.getDataFromExcelFile("Lead", 7, 5);
			String city=eUtil.getDataFromExcelFile("Lead", 7, 6);
			String state=eUtil.getDataFromExcelFile("Lead", 7, 7);
			CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
			cnlp.createNewLead(lName, company, title, email, country, city, state);	
	}
	}
