package practice;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class TestNGPractice {
	//@Ignore
	@Test(priority=2)
	public void createUser()
	{
		System.out.println("user created");
	}
	
	@Test(priority=1,dependsOnMethods= {"createUser","deleteUser"})
	public void modifyUser()
	{
		System.out.println("user modified");
	}
	
	@Test(priority=3,invocationCount=2)
	public void deleteUser()
	{
		//Assert.fail();
		System.out.println("user deleted");
	}

}
