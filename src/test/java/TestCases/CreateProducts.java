package TestCases;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesFileUtility;
import genericUtility.WebdriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductsPage;

public class CreateProducts {

	public static void main(String[] args) throws Throwable {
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
		//Create an object of login page
		LoginPage lp=new LoginPage(driver);
		lp.getUn().sendKeys(USERNAME);
		
		//Inspect password tf and store in a ref var
		lp.getPwd().sendKeys(PASSWORD);
		//Inspect sign in button and store in a ref var
		WebElement butt = lp.getSignInbtn();
		butt.click();
		Thread.sleep(2000);
		Random ran=new Random();
		int rand = ran.nextInt(1000);
		//Create an object of Products page
		ProductsPage pp=new ProductsPage(driver);
		//Inspect Products link and store in a var
		WebElement prod = pp.getProd();
		prod.click();
		Thread.sleep(2000);
		pp.getAddProdBtn().click();
		Thread.sleep(2000);
		pp.getProdnameTF().sendKeys("HP"+rand);
		WebElement quan = pp.getQuanTF();
		quan.clear();
		Thread.sleep(2000);
		quan.sendKeys("10");
		WebElement PPU = pp.getpriceTF();
		PPU.clear();
		Thread.sleep(2000);
		PPU.sendKeys("0.04");
		WebElement category = pp.getProdcatdropdown();
//		//Create an object of Robot class
//		Robot r=new Robot();
//		category.click();
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//		r.keyPress(KeyEvent.VK_ENTER);
//		r.keyRelease(KeyEvent.VK_ENTER);
//		Thread.sleep(3000);
		//create an object of select class
				Select s=new Select(category);
				s.selectByValue("Electricals");
				Thread.sleep(1000);
		WebElement vendor = pp.getVendorIddropdown();
		//vendor.click();
		Select s1=new Select(vendor);
		s1.selectByIndex(4);
	    List<WebElement> gs = s1.getAllSelectedOptions();
	    for(WebElement ele:gs)
	    {
	    	System.out.println("selected option:"+ele.getText());
	    }
	    Thread.sleep(2000);
//		//Create an object of Robot class
//				Robot r1=new Robot();
//				vendor.click();
//				r1.keyPress(KeyEvent.VK_DOWN);
//				r1.keyRelease(KeyEvent.VK_DOWN);
//				r1.keyPress(KeyEvent.VK_DOWN);
//				r1.keyRelease(KeyEvent.VK_DOWN);
//				r1.keyPress(KeyEvent.VK_ENTER);
//				r1.keyRelease(KeyEvent.VK_ENTER);
		
		
				
		
				pp.getCreateprodSubmitBtn().click();
				//validate
				WebElement toastmsg = pp.getToastmsg();
				wutil.waitForVisibilityOfElement(toastmsg, driver);
				String msg = toastmsg.getText();
				System.out.println(msg);
				Thread.sleep(2000);
				if(msg.contains("HP"))
						{
					       System.out.println("Product created");
						}
				else
				{
					System.out.println("product not created");
				}
				Thread.sleep(3000);
				//Create an object of Homepage
				HomePage hp=new HomePage(driver);
				//logout
				WebElement icon = hp.getUserIcon();
				wutil.mouseHoverOnWebElement(driver, icon);
				Thread.sleep(2000);
				hp.getLogoutBtn().click();
				driver.quit();
				

	}

}
