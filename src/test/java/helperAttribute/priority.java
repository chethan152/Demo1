package helperAttribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class priority {
	
	
	@Test(priority=2)
	public void add()
	{
		Reporter.log("add",true);
	}
	
	@Test(priority=-7)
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


}
