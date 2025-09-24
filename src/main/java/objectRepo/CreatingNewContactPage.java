package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreatingNewContactPage {
	
	@FindBy(name="firstname")
	private WebElement firstNameTextFeild;
	
	@FindBy(name="lastname")
	private WebElement lastNameTextFeild;
	
	@FindBy(xpath="//input[@name='account_name']")
	private WebElement organisation_nameTextFeild;
	
	@FindBy(name="title")
	private WebElement titleTextFeild;
	
	@FindBy(name="department")
	private WebElement departmentTextFeild;
	
	@FindBy(name="email")
	private WebElement emailTextFeild;
	
	@FindBy(name="mobile")
	private WebElement mobileTextFeild;
	
	@FindBy(name="mailingcity")
	private WebElement mailingcityTextFeild;
	
	@FindBy(name="mailingstate")
	private WebElement mailingstateTextFeild;
	
	@FindBy(name="mailingcountry")
	private WebElement mailingcountryTextFeild;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	@FindBy(xpath="//input[@name='account_name']/following-sibling::img")
	private WebElement organizationAddIcon;
	
	
	public CreatingNewContactPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	
	public WebElement getFirstNameTextFeild() {
		return firstNameTextFeild;
	}


	public WebElement getLastNameTextFeild() {
		return lastNameTextFeild;
	}


	public WebElement getOrganisation_nameTextFeild() {
		return organisation_nameTextFeild;
	}


	public WebElement getTitleTextFeild() {
		return titleTextFeild;
	}


	public WebElement getDepartmentTextFeild() {
		return departmentTextFeild;
	}


	public WebElement getEmailTextFeild() {
		return emailTextFeild;
	}


	public WebElement getMobileTextFeild() {
		return mobileTextFeild;
	}


	public WebElement getMailingcityTextFeild() {
		return mailingcityTextFeild;
	}


	public WebElement getMailingstateTextFeild() {
		return mailingstateTextFeild;
	}


	public WebElement getMailingcountryTextFeild() {
		return mailingcountryTextFeild;
	}


	public WebElement getSaveButton() {
		return saveButton;
	}
	
	


    public WebElement getOrganizationAddIcon() {
		return organizationAddIcon;
	}


	


	/**
     * This is a business library to create new contact
     * @param fname
     * @param lname
     * @param orgName
     */
	public void CreateNewContact(WebDriver driver,String fname,String lname)
	{
		getFirstNameTextFeild().sendKeys(fname);
		getLastNameTextFeild().sendKeys(lname);
		//getOrganisation_nameTextFeild().sendKeys(orgName);
		getOrganizationAddIcon().click();
		
		SeleniumUtility sUtil=new SeleniumUtility();
		String parentId= sUtil.getCurrentWindowId(driver);
		sUtil.switchToSecondWindow(driver);
		OraganizationsPage op= new OraganizationsPage(driver);
		op.clickOnOrganizationName();
		sUtil.switchToWindowBasedOnId(driver, parentId);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new contact
	 * @param lname
	 * @param title
	 * @param department
	 * @param email
	 * @param mobile
	 */
	
	public void CreateNewContact(String lname,String title,String department,String email,String mobile)
	{
		getLastNameTextFeild().sendKeys(lname);
		getTitleTextFeild().sendKeys(title);
		getDepartmentTextFeild().sendKeys(department);
		getEmailTextFeild().sendKeys(email);
		getMobileTextFeild().sendKeys(mobile);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new contact
	 * @param lname
	 * @param department
	 * @param mobile
	 * @param email
	 * @param mailCity
	 * @param mailState
	 * @param country
	 */
	public void CreateNewContact(String lname,String department,String mobile,String email,String mailCity,String mailState,String country)
	{
		getLastNameTextFeild().sendKeys(lname);
		getDepartmentTextFeild().sendKeys(department);
		getMobileTextFeild().sendKeys(mobile);
		getEmailTextFeild().sendKeys(email);
		getMailingcityTextFeild().sendKeys(mailCity);
		getMailingstateTextFeild().sendKeys(mailState);
		getMailingcountryTextFeild().sendKeys(country);
		getSaveButton().click();
		
	}
}
