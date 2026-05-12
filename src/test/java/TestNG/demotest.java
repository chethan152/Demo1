package TestNG;

import static org.testng.Assert.assertEquals;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class demotest {
	
	@Test
	public void demo()
	{
		String expectedTitle="Facebook";
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		
		Assert.assertEquals(actualTitle, expectedTitle);
		System.out.println("step1");
		System.out.println("step2");
		
	}
	

}
