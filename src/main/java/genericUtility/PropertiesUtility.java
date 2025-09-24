package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * This is an utility class to work with Properties file
 * @author Lakshmi
 * 
 */

public class PropertiesUtility {
	/**
	 * This is a generic method to fetch data from properties file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
    public String getDataFromPropertiesFile(String key) throws IOException
    {
    	FileInputStream fis=new FileInputStream(IpathUtility.propertiesPath);
    	//Properties class is a subclass of Hashtable, used to maintain key-value pairs
    	Properties prop=new Properties();
    	prop.load(fis);
    	String value=prop.getProperty(key);
    	return value;
    	
    }
}
