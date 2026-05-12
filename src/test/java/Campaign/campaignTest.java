package Campaign;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebdriverUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;


@Listeners(ListenerUtility.ListenerImplementation.class)

public class campaignTest extends BaseClass{
	
	@Test(groups="smoke")
	
	public void toCreateCampaignWithExpDateTest() throws Throwable
	{
		
		
		ExcelUtility eutil=new ExcelUtility();
		JavaUtility jutil=new JavaUtility();
		
		
		HomePage hp=new HomePage(driver);
		//Create an object of Campaign page 
		CampaignPage cp=new CampaignPage(driver);
		//Inspect Create Campaign button and click on it
		cp.getCreateCampBtn().click();
		Thread.sleep(2000);
		String campname = eutil.ToReadDataFromExcel("Campaign", 1, 2);
		String target = eutil.ToReadDataFromExcel("Campaign", 1, 3);
		
		Thread.sleep(2000);
		String datereq = jutil.togetReqDate(30);
		Random ran=new Random();
		int rand = ran.nextInt(1000);
		cp.getCampaignNameTF().sendKeys(campname+rand);
		//Inspect date 
		cp.getDateTF().sendKeys(datereq);
		Thread.sleep(2000);
		cp.getAudienceTF().sendKeys("ch");
		Thread.sleep(2000);
		cp.getStatusTF().sendKeys("Active");
		Thread.sleep(2000);
		WebElement size = cp.getTargetTF();
		size.clear();
		size.sendKeys(target);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys("welcome");
		Thread.sleep(2000);
		cp.getCreateCampSubmitBtn().click();
		
		//validate
		WebElement toastmsg = cp.getToastmsg();
		WebdriverUtility wutil = null;
		wutil.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		Assert.assertTrue(msg.contains(campname));
		cp.getClosemsg().click();
		
		if(msg.contains("Testmnk"))
		{
			System.out.println("campaign created");
		}
		else
		{
			System.out.println("not created");
		}
       Thread.sleep(5000);
		
		//logout
		WebElement icon = hp.getUserIcon();
		wutil.mouseHoverOnWebElement(driver, icon);
		hp.getLogoutBtn().click();
		driver.quit();

	}
	

}
