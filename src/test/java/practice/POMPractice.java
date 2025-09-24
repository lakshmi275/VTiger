package practice;

import java.io.IOException;

import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.LoginPage;

 public class POMPractice {

	public static void main(String[] args) throws IOException {
		PropertiesUtility pUtil=new PropertiesUtility();
		SeleniumUtility sUtil= new SeleniumUtility();
		ChromeDriver driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 15);
		String url=pUtil.getDataFromPropertiesFile("url");
		String usn=pUtil.getDataFromPropertiesFile("username");
		String pwd=pUtil.getDataFromPropertiesFile("password");
		sUtil.getApplication(driver, url);
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(usn, pwd);

	 }
 }

 