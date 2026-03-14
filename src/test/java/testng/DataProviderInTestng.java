package testng;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderInTestng {
	
	
//	
//	@Test(dataProvider = "testdata")
//	void RunAddition(String a,String b)
//	{
//		System.out.println(a+" "+b);
//		
//	}
//	@DataProvider(name="testdata",indices = {0})
//	public Iterator<Object[]> getData()
//	{
//		List<Object[]> l=new ArrayList<Object[]>();
//l.add(new Object[] {"add","hi"});
//l.add(new Object[] {"add1","hi1"});
//return l.iterator();
//
//		
//		
//	}

	 @Test(dataProvider = "logindata", dataProviderClass = ExcelDataProvider.class)
	public void logintest(String username,String password)
	{
		
		 System.out.println("Username: " + username);
	        System.out.println("Password: " + password);

		
	}
}
		