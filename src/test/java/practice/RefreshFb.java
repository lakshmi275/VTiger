package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.SeleniumUtility;

public class RefreshFb {

	public static void main(String[] args) throws InterruptedException {
   /* WebDriver driver=new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.manage().window().maximize();
    driver.get("https://www.facebook.com/");
    WebElement ele= driver.findElement(By.xpath("//input[@id='email']"));
    ele.sendKeys("hamuan@gmail.com");
    driver.navigate().refresh();
    //Thread.sleep(2000);
    ele.sendKeys("maruti@gmail.com");*/
		
	SeleniumUtility sUtil=new SeleniumUtility();
	WebDriver driver=new ChromeDriver();
	sUtil.maximizeWindow(driver);
	sUtil.implicitWait(driver, 15);
	sUtil.getApplication(driver, "https://www.facebook.com/");
	WebElement ele= driver.findElement(By.xpath("//input[@id='email']"));
	ele.sendKeys("hamuan@gmail.com");
	Thread.sleep(2000);
	driver.navigate().refresh();
	Thread.sleep(2000);
    ele.sendKeys("maruti@gmail.com");
	
	}

}
