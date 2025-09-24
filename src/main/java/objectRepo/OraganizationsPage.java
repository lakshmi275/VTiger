package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OraganizationsPage {
	@FindBy(xpath="//a[@class='listFormHeaderLinks']/../../following-sibling::tr/td/a")
	private WebElement organizationName;
	
	public OraganizationsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrganizationName() {
		return organizationName;
	}
	
	public void clickOnOrganizationName()
	{
		getOrganizationName().click();
	}

}
