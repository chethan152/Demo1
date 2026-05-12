package Screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class SSWebPageWithDiffDateAndTime {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		
		//It will print the current date,time
		Date d=new Date();
		System.out.println(d);
		String newDate = d.toString().replace(" ", "_").replace(":", "_");
		System.out.println(newDate);
		
		TakesScreenshot tks=(TakesScreenshot)driver;
		File src = tks.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/takeSS_"+newDate+".png");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		
		
		

	}

}
