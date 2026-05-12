package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class demoTestSoft {
	@Test
	public void softasserttest()
	{
		String expectedTitle="Facebook";
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		
		//Create an object of SoftAssert class since softAssert is a non static method
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(actualTitle, expectedTitle);
		System.out.println("step1");
		System.out.println("step2");
		soft.assertAll();
		
		
		
	}

}
