package Screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SSFBwebEle {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		
		WebElement ele = driver.findElement(By.id("nav-logo-sprites"));
		File src = ele.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/amazelem.png");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		

	}

}
