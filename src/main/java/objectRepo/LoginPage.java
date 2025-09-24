package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
 // Declaration of WebElements
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement usernameTextField;
	
	@FindBy(xpath="//input[@name='user_password']")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//input[@id='submitButton']")
	private WebElement loginbuttonTextField ;
	
	//Initialization of webelements
	//LoginPage is a constructor so should not give return type
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}


	//public getters
	
	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginbuttonTextField() {
		return loginbuttonTextField;
	}
	
	//utilization of webelements
	
	public void loginToApplication(String UN, String PWD)
	{
		getUsernameTextField().sendKeys(UN);
		getPasswordTextField().sendKeys(PWD);
		getLoginbuttonTextField().click();
	}
}
