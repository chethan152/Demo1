package helperAttribute;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProvider {
	
	@Test(dataProvider="details")
	public void login(String un,String pwd)
	{
		System.out.println(un+"===="+pwd);
	}
	
	@DataProvider
	public Object[][] details()
	{
		//Create an object of 2 dimensional object array
		Object[][] obj=new Object[3][2];
		obj[0][0]="dhoni";
		obj[0][1]="dhoni7";
		obj[1][0]="virat";
		obj[1][1]="virat18";
		obj[2][0]="Rohit";
		obj[2][1]="Rohit45";
		
		return obj;
		
		
	}
	
}
