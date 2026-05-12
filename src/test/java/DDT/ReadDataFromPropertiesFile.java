package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ReadDataFromPropertiesFile {

	public static void main(String[] args) throws IOException, InterruptedException {
		//Create an object of java representation file
		FileInputStream fis=new FileInputStream("./src/test/resources/Commondata.properties");
		//Create an object of java properties file
        Properties prop=new Properties();
        //load keys
        prop.load(fis);
        //get properties
        String BROWSER = prop.getProperty("Browser");
        String URL = prop.getProperty("Url");
        String USERNAME = prop.getProperty("Username");
        String PASSWORD = prop.getProperty("Password");
        
        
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
        
        //Actual script
		//Maximize the browser window
		driver.manage().window().maximize();
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		//Inspect username tf and store in a ref var
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		
		//Inspect password tf and store in a ref var
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		//Inspect sign in button and store in a ref var
		WebElement butt = driver.findElement(By.xpath("//button[text()='Sign In']"));
		butt.click();
		Thread.sleep(2000);
		//logout
				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
				Actions a=new Actions(driver);
				a.moveToElement(icon).perform();
				driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
                driver.quit();
	}

}
