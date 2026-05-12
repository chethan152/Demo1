package TestCases;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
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

public class CreateCampaignandContacts {

	public static void main(String[] args) throws InterruptedException, AWTException  {
		
       
		ChromeOptions settings =  new ChromeOptions();
		Map<String,Object> prefs = new HashMap<>();
		 prefs.put("profile.password_manager_leak_detection", false);
	    settings.setExperimentalOption("prefs", prefs);
		WebDriver driver=new ChromeDriver(settings); 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		//login
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		// create campaign4
		driver.findElement(By.name("campaignName")).sendKeys("khm");
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys("100");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		
		String msg= toastmsg.getText();
		if(msg.contains("khm")) {
			System.out.println("campaign with date successfully created");
		}
		else {
			System.out.println("campaign not created");
		}
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
		
		// create contact
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		driver.findElement(By.name("organizationName")).sendKeys("Kurl On");
		driver.findElement(By.name("title")).sendKeys("SM");
		driver.findElement(By.name("department")).sendKeys("marketing");
		driver.findElement(By.name("contactName")).sendKeys("Nikil");
		driver.findElement(By.name("mobile")).sendKeys("9849578451");
		driver.findElement(By.name("email")).sendKeys("Likil13@gmail.com");
		driver.findElement(By.xpath("//label[text()='Campaign']/following::button[1]")).click();
		String parentWindow = driver.getWindowHandle();
		for(String window: driver.getWindowHandles()) {
			if(window.equals(parentWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
		
		Thread.sleep(3000);
		driver.switchTo().window(parentWindow);
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='search-criteria']"));
		Select select = new Select(dropdown);
		select.selectByVisibleText("Campaign Name");
		Thread.sleep(2000);
		driver.findElement(By.id("search-input")).sendKeys("khm");
		driver.findElement(By.xpath("//a[text()='khm']")).click();
		driver.switchTo().window(parentWindow);
		driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
		driver.quit();
		
		
		
		
		

	}

}
