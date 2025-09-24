package practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.ExcelUtility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;

public class TC_001Practice {
	@Test
	public void LE_001() throws IOException
	{
		WebDriver driver= new ChromeDriver();
		PropertiesUtility pUtil=new PropertiesUtility();
		SeleniumUtility sUtil= new SeleniumUtility();
		
		String userName=pUtil.getDataFromPropertiesFile("username");
		String password=pUtil.getDataFromPropertiesFile("password");
		String url=pUtil.getDataFromPropertiesFile("url");
		
		sUtil.getApplication(driver, url);
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 20);
		
		LoginPage lg=new LoginPage(driver);
		lg.loginToApplication(userName, password);
		
		HomePage homepg= new HomePage(driver);
		homepg.clickOnLeads();
		
		LeadsPage leadPage=new LeadsPage(driver);
		leadPage.clickOnCreateNewLeadIcon();
		
		ExcelUtility eUtil=new ExcelUtility();
		String fname=eUtil.getDataFromExcelFile("Lead", 1, 1);
		String lname=eUtil.getDataFromExcelFile("Lead",1,2);
		String company=eUtil.getDataFromExcelFile("Lead",1,3);
	
		CreatingNewLeadPage createNewLead= new CreatingNewLeadPage(driver);
		createNewLead.createNewLead(fname, lname, company);
		
		homepg.signOutOperation(driver);
		driver.quit();		
	}
	
}
