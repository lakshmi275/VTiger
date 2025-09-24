package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class HomePage {
 @FindBy (xpath="//a[@href=\'index.php?module=Leads&action=index\']")
 private WebElement leadsMenu;
 
 @FindBy(xpath="//a[@href='index.php?module=Contacts&action=index']")
 private WebElement cotactsMenu;
 
 @FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
 private WebElement accountsIcon;
 
 @FindBy (xpath="//a[text()='Sign Out']")
 private WebElement signoutOption;
 
 public HomePage(WebDriver driver)
 {
	 PageFactory.initElements(driver, this);
 }

public WebElement getLeadsMenu() {
	return leadsMenu;
}

public WebElement getCotactsMenu() {
	return cotactsMenu;
}

public WebElement getAccountsIcon() {
	return accountsIcon;
}

public WebElement getSignoutOption() {
	return signoutOption;
}

public void clickOnLeads()
{
	getLeadsMenu().click();
}

public void clickOnContactMenu()
{
	getCotactsMenu().click();
}
 
/**
 * This is a business library to perform sign out operation
 * @param driver
 */
 public void signOutOperation(WebDriver driver)
 {
	 SeleniumUtility sUtil=new SeleniumUtility();
	 sUtil.mouseHoveringAction(driver, getAccountsIcon());
	// sUtil.selectOptionByVisibleText(signoutOption, "Sign Out");
	 getSignoutOption().click();
 }
 	
}
