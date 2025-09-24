package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	
	@Test 
	
	public void strictLevelComparisonHardAssertion()
	{
		String expectedValue="Raju";
		String actualValue="Raj";
		
		//Assert.assertEquals(actualValue,expectedValue );
		Assert.assertTrue(actualValue.equals(expectedValue));
		System.out.println("Hard assertion strict level validation executed");
		//Assert.assertTrue(actualValue.equals(expectedValue));
		
	}
	
	public void containsLevelComparisonHardAssertion()
	{
		String expectedValue="don";
		String actualValue="London";
//		Assert.assertTrue(actualValue.contains(expectedValue));
		Assert.assertEquals(actualValue.contains(expectedValue),true );
		System.out.println("Hard assertion contains level validation executed");
	}
}
