package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class apps {
	
	 @Test(priority = 0)
	 public void amazon()
	 {
		 Reporter.log("amazon",true);
	 }
	 
	 @Test(priority = -1)
	 public void bigBasket()
	 {
		 Reporter.log("bigBasket",true);
	 }
	 
	 @Test(priority = 3)
	 public void baskinRobbin()
	 {
		 Reporter.log("baskinRobbin",true);
	 }
	 
	 @Test(priority = 3)
	 public void cricBuzz()
	 {
		 Reporter.log("cricBuzz",true);
	 }
	 

}
