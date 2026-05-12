package helperAttribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class enabled {
	@Test
	public void add()
	{
		Reporter.log("add",true);
	}
	
	@Test(enabled=false)
	public void sub()
	{
		Reporter.log("sub",true);
	}
	
	@Test(priority=-8)
	public void mul()
	{
	Reporter.log("mul",true);
	}
}


