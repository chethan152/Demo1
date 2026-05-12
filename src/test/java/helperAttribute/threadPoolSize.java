package helperAttribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class threadPoolSize {
	@Test(invocationCount=5,threadPoolSize = 3)
	public void login() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		Reporter.log("login done",true);
		Thread.sleep(2000);
		driver.quit();
	}

}
