package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();

        PropertiesUtility prop= new PropertiesUtility();
        String url=prop.getDataFromPropertiesFile("url");
		driver.get(url);
		String un=prop.getDataFromPropertiesFile("username");
		String pswd=prop.getDataFromPropertiesFile("password");
		System.out.println(un);
		System.out.println(pswd);
		
		}

}
