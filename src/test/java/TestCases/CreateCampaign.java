package TestCases;


import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebdriverUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class CreateCampaign {

	public static void main(String[] args) throws Throwable {
		
		//Create an object for all utilities
		PropertiesFileUtility putil=new PropertiesFileUtility();
		ExcelUtility eutil=new ExcelUtility();
		JavaUtility jutil=new JavaUtility();
		WebdriverUtility wutil=new WebdriverUtility();
		
		String BROWSER = putil.toReadDataFromPropertiesFile("Browser");
		String URL = putil.toReadDataFromPropertiesFile("Url");
		String USERNAME = putil.toReadDataFromPropertiesFile("Username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("Password");
        
        
        WebDriver driver=null;
        if(BROWSER.equals("Chrome"))
        {
        ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		driver=new ChromeDriver(settings);
        }
        
        else if(BROWSER.equals("Edge"))
        {
        	driver=new EdgeDriver();
        }
        
        else if(BROWSER.equals("Firefox"))
        {
        	driver=new FirefoxDriver();
        }
		//Maximize the browser window
		driver.manage().window().maximize();
		//Implicit wait
		wutil.waitForPageToLoad(driver);
		driver.get(URL);
		//Create an object of LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		
		//Inspect password tf 
		lp.getPwd().sendKeys(PASSWORD);
		//Inspect sign in button and store in a ref var
		WebElement butt = lp.getSignInbtn();
		butt.click();
		Thread.sleep(2000);
		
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
		wutil.waitForVisibilityOfElement(toastmsg, driver);
		String msg = toastmsg.getText();
		
		if(msg.contains("Testmnn"))
		{
			System.out.println("campaign created");
		}
		else
		{
			System.out.println("not created");
		}
       Thread.sleep(5000);
		//Create an object of Homepage
       HomePage hp=new HomePage(driver);
		//logout
		WebElement icon = hp.getUserIcon();
		wutil.mouseHoverOnWebElement(driver, icon);
		hp.getLogoutBtn().click();
		driver.quit();
	}

}



