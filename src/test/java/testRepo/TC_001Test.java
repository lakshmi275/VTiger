package testRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.Listenersimplementation.class)
public class TC_001Test extends BaseClass{
	@Test(groups= {"smoke","sanity"})
   public void LE_001() throws EncryptedDocumentException, IOException {
	   HomePage homepg= new HomePage(driver);
		homepg.clickOnLeads();
		
		LeadsPage leadPage=new LeadsPage(driver);
		leadPage.clickOnCreateNewLeadIcon();
		String fName=eUtil.getDataFromExcelFile("Lead", 1, 1);
		String lName=eUtil.getDataFromExcelFile("Lead", 1, 2);
		
		String company=eUtil.getDataFromExcelFile("Lead", 1, 3);
		CreatingNewLeadPage createNewLead= new CreatingNewLeadPage(driver);
		Assert.fail(); // to check listner working, manually failing 
		createNewLead.createNewLead(fName, lName, company);   
   }
	
	@Test
	
	public void demo()
	{
		System.out.println("Demo executed");
	}
	}

