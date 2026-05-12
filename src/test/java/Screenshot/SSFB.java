package Screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;

public class SSFB {
	
	public static void main(String[] args) throws InterruptedException, IOException 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		TakesScreenshot tks=(TakesScreenshot)driver;
		File src = tks.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/fb.png");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		
	}
	
	
	
}
		
		
	
