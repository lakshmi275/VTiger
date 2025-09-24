package practice;

import genericUtility.JavaUtility;

public class PracticingJavaUtilityClass {

	public static void main(String[] args) {
		JavaUtility jUtil=new JavaUtility();
		String dateStamp=jUtil.getCalendarDetails("dd-MM-YYYY");
		System.out.println(dateStamp);
		String dataTimeStamp=jUtil.getCalendarDetails("dd-MM-YY hh-mm-ss");
		System.out.println(dataTimeStamp);
		System.out.println(jUtil.generateRandomNumbers(2000));
	
	}

}
